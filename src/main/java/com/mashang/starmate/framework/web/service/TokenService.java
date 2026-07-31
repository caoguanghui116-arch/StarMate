package com.mashang.starmate.framework.web.service;

import com.mashang.starmate.common.utils.SecurityUtils;
import com.mashang.starmate.common.utils.LoginUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * Token 认证服务
 *
 * <p>基于 Redis 的令牌（Token）生成、验证、刷新和销毁服务，是整个系统的身份认证核心组件。
 * 该类位于 framework.web.service 模块中，属于框架层的基础服务，供所有需要认证的场景复用。
 *
 * <h3>核心职责：</h3>
 * <ul>
 *   <li><b>令牌生成</b>：用户登录成功后，生成唯一的 UUID 令牌，并将用户ID存入 Redis</li>
 *   <li><b>令牌验证</b>：请求到达时，从请求头中提取 Token，查询 Redis 获取对应的用户ID</li>
 *   <li><b>令牌续期（滑动过期）</b>：每次校验 Token 有效时，刷新其在 Redis 中的过期时间，实现"活跃用户自动续期"</li>
 *   <li><b>令牌销毁</b>：用户登出时，从 Redis 中删除 Token，使其立即失效</li>
 * </ul>
 *
 * <h3>Redis 键设计：</h3>
 * <pre>
 * Key 格式：   login:token:{uuid令牌}
 * Value 类型： String（用户ID的字符串形式）
 * 示例：       login:token:a1b2c3d4e5f6789012345678 → "10001"
 * 过期时间：   expireTime 分钟（默认720分钟 = 12小时），每次校验后刷新
 * </pre>
 *
 * <h3>过期策略 —— 滑动过期（Sliding Expiration）：</h3>
 * <p>采用"每次访问续期"的策略：
 * <ol>
 *   <li>用户登录时，Token 写入 Redis，设置初始 TTL 为 expireTime 分钟（默认12小时）</li>
 *   <li>每次通过 getUserIdByToken() 校验 Token 时，调用 redisTemplate.expire() 将 TTL 重置为 expireTime 分钟</li>
 *   <li>如果用户在 expireTime 分钟内没有任何操作，Token 自动过期被 Redis 删除</li>
 *   <li>用户主动登出时，调用 removeToken() 立即删除 Token</li>
 * </ol>
 * 这种策略的优点是：活跃用户不会因为固定时间到期而被强制退出；非活跃用户的 Token 能够及时回收，节约 Redis 内存。
 *
 * <h3>配置项说明：</h3>
 * <ul>
 *   <li><b>token.expireTime</b>：令牌有效期（分钟），默认 720。可在 application.yml 中覆盖</li>
 *   <li><b>token.header</b>：HTTP 请求头中携带 Token 的字段名，默认 "Authentication"</li>
 *   <li><b>token.secret</b>：令牌签名密钥（当前版本未使用，预留用于 JWT 签名场景）</li>
 * </ul>
 *
 * <h3>安全注意事项：</h3>
 * <ul>
 *   <li>Token 存储在 Redis 中，生产环境应配置 Redis 密码认证和网络隔离</li>
 *   <li>当前 Token 仅关联 userId 未关联用户权限信息，权限校验需额外查询数据库</li>
 *   <li>UUID 虽然不可预测，但在极高安全要求场景建议使用更安全的随机数生成器（如 SecureRandom）</li>
 * </ul>
 *
 * @author StarMate
 */
@Component  // 标识为 Spring 通用组件，区别于 @Service/@Repository，适合框架层工具类
public class TokenService {

    /**
     * Redis 字符串操作模板
     *
     * <p>StringRedisTemplate 专用于操作 Redis String 类型的数据，键和值均为 String。
     * 相比 RedisTemplate，无需配置序列化器即可直接读写作字符串，简化配置。
     * 由 Spring Boot 自动配置注入（需引入 spring-boot-starter-data-redis 依赖）。
     */
    @Autowired
    private StringRedisTemplate redisTemplate;

    /**
     * 令牌有效期（单位：分钟）
     *
     * <p>从配置文件读取，默认值 720 分钟（12小时）。
     * 登录成功后写入 Redis 时使用该值设置初始 TTL，
     * 每次 Token 校验通过后也使用该值刷新 TTL。
     * 可在 application.yml 中通过 token.expireTime 自定义。
     */
    @Value("${token.expireTime:720}")
    private int expireTime;

    /**
     * HTTP 请求头中携带 Token 的字段名
     *
     * <p>默认值为 "Authentication"，符合 RESTful API 的常见约定。
     * 前端请求时需在 Header 中携带：Authentication: <token值>
     * 可在 application.yml 中通过 token.header 自定义。
     */
    @Value("${token.header:Authentication}")
    private String tokenHeader;

    /**
     * 令牌签名密钥（预留字段）
     *
     * <p>当前版本使用 UUID 作为 Token 并存储在 Redis 中，暂未使用此密钥。
     * 预留用于未来升级为 JWT（JSON Web Token）自包含令牌时的签名密钥。
     * 默认值为占位字符串，生产环境务必修改为随机强密钥。
     */
    @Value("${token.secret:abcdefghijklmnopqrstuvwxyz}")
    private String secret;

    /**
     * Redis 中存储 Token 的 Key 前缀
     *
     * <p>完整 Key = TOKEN_PREFIX + token
     * 使用统一前缀便于：
     * <ol>
     *   <li>在 Redis 中通过 keys/login:token:* 命令快速定位所有在线用户</li>
     *   <li>与其他业务缓存的 Key 做命名空间隔离</li>
     *   <li>方便运维排查和监控在线用户数</li>
     * </ol>
     */
    private static final String TOKEN_PREFIX = "login:token:";

    /**
     * 创建登录令牌
     *
     * <p>用户登录成功后被调用，生成唯一的 UUID Token 并将用户信息关联存入 Redis。
     * 执行流程：
     * <ol>
     *   <li>使用 UUID.randomUUID() 生成全局唯一的 Token 字符串（去掉连字符，生成32位十六进制字符串）</li>
     *   <li>在 LoginUser 对象中记录 Token、登录时间和过期时间戳（毫秒级）</li>
     *   <li>以 "login:token:{token}" 为 Key，userId 的字符串形式为 Value，写入 Redis 并设置 TTL</li>
     *   <li>将用户信息写入 SecurityUtils 的 ThreadLocal 上下文，供当前请求线程的后续逻辑使用</li>
     * </ol>
     *
     * <p>注意：当前 Redis 中只存储了 userId，未序列化完整的 LoginUser 对象。如需在 Token 校验时
     * 快速获取用户昵称、角色等信息，可考虑将 LoginUser 以 JSON 格式存入 Redis。
     *
     * @param loginUser 登录用户信息对象，包含 userId、username、user 等字段
     * @return 生成的 UUID Token 字符串（32位十六进制，无连字符）
     */
    public String createToken(LoginUser loginUser) {
        // 生成全局唯一的UUID，去掉连字符后作为Token（如 "a1b2c3d4e5f6789012345678"）
        String token = UUID.randomUUID().toString().replace("-", "");

        // 在LoginUser对象中记录Token元数据（当前未持久化到Redis，仅设入内存对象）
        loginUser.setToken(token);
        loginUser.setLoginTime(System.currentTimeMillis());
        // 计算Token的过期时间戳（毫秒）= 当前时间 + 有效期分钟数 * 60秒 * 1000毫秒
        loginUser.setExpireTime(System.currentTimeMillis() + expireTime * 60 * 1000L);

        // 构建Redis Key：login:token:{uuid}
        String userKey = TOKEN_PREFIX + token;
        // 将用户ID以字符串形式存入Redis，并设置过期时间（滑动过期策略的初始设置）
        redisTemplate.opsForValue().set(userKey, String.valueOf(loginUser.getUserId()), expireTime, TimeUnit.MINUTES);

        // 将当前用户信息写入ThreadLocal安全上下文，供本请求线程后续使用
        SecurityUtils.setUserId(loginUser.getUserId());
        SecurityUtils.setUsername(loginUser.getUsername());

        return token;
    }

    /**
     * 根据 Token 获取用户ID（同时续期令牌）
     *
     * <p>这是 Token 校验的核心方法，通常在拦截器或过滤器中调用。
     * 执行流程：
     * <ol>
     *   <li>参数校验：Token 为 null 或空字符串直接返回 null</li>
     *   <li>拼接 Redis Key，查询是否存在对应的 userId</li>
     *   <li>若 Key 不存在（已过期或被删除），返回 null —— 请求将被拒绝</li>
     *   <li>若 Key 存在，调用 redisTemplate.expire() 刷新 TTL，实现滑动过期</li>
     *   <li>返回 userId（Long 类型），后续可据此查询用户详情</li>
     * </ol>
     *
     * <p><b>滑动过期机制</b>：每次校验通过后重置 TTL，确保：
     * <ul>
     *   <li>活跃用户（频繁操作）的 Token 不会因为固定时间到期而意外失效</li>
     *   <li>非活跃用户（长时间无操作）的 Token 到期后自动清除，不会一直占用 Redis 内存</li>
     * </ul>
     *
     * @param token 从 HTTP 请求头中提取的 Token 字符串
     * @return 对应的用户ID（Long）；Token 无效或已过期时返回 null
     */
    public Long getUserIdByToken(String token) {
        // 参数校验：空Token直接返回null
        if (token == null || token.isEmpty()) {
            return null;
        }
        // 拼接Redis Key
        String userKey = TOKEN_PREFIX + token;
        // 从Redis查询userId
        String userIdStr = redisTemplate.opsForValue().get(userKey);
        if (userIdStr == null) {
            // Token已过期或不存在
            return null;
        }
        // 滑动过期：刷新TTL，重置为完整的expireTime分钟
        redisTemplate.expire(userKey, expireTime, TimeUnit.MINUTES);
        // 将字符串userId转换为Long返回
        return Long.valueOf(userIdStr);
    }

    /**
     * 删除令牌（用户登出时调用）
     *
     * <p>从 Redis 中直接删除 Token Key，使该 Token 立即失效。
     * 删除后，后续携带该 Token 的请求将无法通过 getUserIdByToken() 校验。
     *
     * <p><b>与过期策略的关系</b>：
     * <ul>
     *   <li>登出是主动失效：用户点击"退出登录"按钮 → 调用此方法立即删除 → Token 即时失效</li>
     *   <li>过期是被动失效：用户长时间无操作 → Redis TTL 到期自动删除 → Token 自动失效</li>
     * </ul>
     *
     * @param token 需要失效的 Token 字符串，可以为 null（方法内部做空值保护）
     */
    public void removeToken(String token) {
        // 空值保护，避免NPE和无效的Redis DEL操作
        if (token != null && !token.isEmpty()) {
            // 从Redis中删除对应的Token Key
            redisTemplate.delete(TOKEN_PREFIX + token);
        }
    }
}
