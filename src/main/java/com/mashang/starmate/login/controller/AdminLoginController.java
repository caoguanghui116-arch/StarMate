package com.mashang.starmate.login.controller;

import com.mashang.starmate.common.vo.AjaxResult;
import com.mashang.starmate.domain.entity.SysUser;
import com.mashang.starmate.domain.model.LoginUser;
import com.mashang.starmate.common.utils.SecurityUtils;
import com.mashang.starmate.common.utils.StringUtils;
import com.mashang.starmate.framework.web.service.TokenService;
import com.mashang.starmate.system.service.ISysUserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.web.bind.annotation.*;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;
import java.io.UnsupportedEncodingException;
import java.util.Random;
import java.util.concurrent.TimeUnit;

/**
 * 管理员登录控制器
 *
 * <p>负责处理管理后台的所有认证相关请求，包括两种登录方式和登出操作。
 * 该类位于 login.controller 包中，是系统认证入口的 Web 层组件。
 *
 * <h3>支持的认证方式：</h3>
 * <ul>
 *   <li><b>用户名密码登录</b>（POST /admin/login）：传统表单登录方式，需要输入用户名和密码</li>
 *   <li><b>邮箱验证码登录</b>（POST /admin/emailLogin）：先调用发送验证码接口获取6位数字验证码，
 *       再凭邮箱和验证码完成登录，适用于忘记密码或便捷登录场景</li>
 *   <li><b>登出</b>（POST /admin/logout）：清除登录态，使当前 Token 失效</li>
 * </ul>
 *
 * <h3>验证码安全机制：</h3>
 * <ol>
 *   <li><b>有效期控制</b>：验证码存入 Redis 后 5 分钟自动过期</li>
 *   <li><b>发送频率限制</b>：同一邮箱 1 分钟内只能发送一次验证码（通过 sendLockKey 实现）</li>
 *   <li><b>一次性使用</b>：登录成功后立即删除验证码，防止重放攻击</li>
 *   <li><b>邮件发送失败回滚</b>：邮件发送异常时清除已写入 Redis 的验证码和锁定标记</li>
 * </ol>
 *
 * <h3>用户类型（userType）说明：</h3>
 * <ul>
 *   <li>"00" —— 超级管理员（最高权限）</li>
 *   <li>"03" —— 普通管理员（管理后台运营人员）</li>
 *   <li>其他值 —— 非管理员账号（如学员、教练），不允许登录管理后台</li>
 * </ul>
 *
 * <h3>Redis 键命名规范（本控制器使用）：</h3>
 * <ul>
 *   <li><b>admin:email:login:code:{email}</b> —— 邮箱验证码，TTL 5 分钟</li>
 *   <li><b>admin:email:send:lock:{email}</b> —— 发送频率锁，TTL 1 分钟</li>
 * </ul>
 *
 * @author StarMate
 */
@Api(tags = "管理员登录管理")                         // Swagger API文档分组标签
@RestController                                       // 标识为 REST 控制器（@Controller + @ResponseBody）
@RequestMapping("/admin")                             // 统一路径前缀，所有接口均以 /admin 开头
public class AdminLoginController {

    /**
     * Spring 邮件发送器
     *
     * <p>由 spring-boot-starter-mail 自动配置注入，用于发送 HTML/纯文本邮件。
     * 邮件服务器配置（SMTP 地址、端口、账号、密码等）在 application.yml 的 spring.mail 下。
     */
    @Autowired
    private JavaMailSender mailSender;

    /**
     * Redis 字符串操作模板
     *
     * <p>用于存储和校验验证码、发送频率锁等临时数据。
     * 选择 Redis 而非内存 Map 的原因：支持分布式部署下多实例共享、自动过期无需手动清理。
     */
    @Autowired
    private StringRedisTemplate redisTemplate;

    /**
     * 系统用户服务（查询管理员账号信息）
     */
    @Autowired
    private ISysUserService userService;

    /**
     * Token 认证服务（生成、校验、销毁登录令牌）
     */
    @Autowired
    private TokenService tokenService;

    /**
     * 邮件发件人地址
     *
     * <p>从配置文件 spring.mail.username 读取，通常与 SMTP 认证账号一致。
     * 该值在发送邮件时作为"发件人"（From）字段使用。
     */
    @Value("${spring.mail.username}")
    private String FROM_EMAIL;

    // ==================== 邮箱验证码 ====================

    /**
     * 向管理员邮箱发送登录验证码
     *
     * <p>生成 6 位数字验证码，通过 SMTP 邮件发送到指定管理员邮箱。
     * 验证码存储到 Redis 中，有效期为 5 分钟，同一邮箱 1 分钟内只能发送一次。
     *
     * <p><b>Redis 键设计：</b>
     * <ul>
     *   <li>验证码存储：Key = "admin:email:login:code:{email}", TTL = 5 分钟</li>
     *   <li>频率锁定：Key = "admin:email:send:lock:{email}", TTL = 1 分钟</li>
     * </ul>
     *
     * <p><b>处理流程：</b>
     * <ol>
     *   <li>参数校验：邮箱为空直接拒绝</li>
     *   <li>频率检查：查询 sendLockKey 是否存在，存在则拒绝（1分钟内已发过）</li>
     *   <li>生成 6 位随机数字验证码（使用 Random.nextInt + String.format 左补零）</li>
     *   <li>将验证码和发送锁写入 Redis，分别设置 5 分钟和 1 分钟 TTL</li>
     *   <li>通过 JavaMailSender 发送纯文本邮件</li>
     *   <li>发送失败时回滚：删除 Redis 中的验证码和锁定记录，返回错误信息</li>
     * </ol>
     *
     * @param email 管理员邮箱地址
     * @return AjaxResult：成功返回 "验证码已发送至您的邮箱，请查收"，失败返回具体错误原因
     */
    @ApiOperation("发送管理员验证码")
    @PostMapping("/sendEmailCode")
    public AjaxResult sendEmailCode(@RequestParam String email) {
        // 参数校验：邮箱必填
        if (StringUtils.isEmpty(email)) {
            return AjaxResult.error("邮箱不能为空");
        }

        // ----- 防刷机制：检查1分钟内的发送频率锁 -----
        String sendLockKey = "admin:email:send:lock:" + email;
        if (Boolean.TRUE.equals(redisTemplate.hasKey(sendLockKey))) {
            return AjaxResult.error("验证码发送过于频繁，请1分钟后再试");
        }

        // ----- 生成6位数字验证码 -----
        // Random.nextInt(999999) 生成 [0, 999998] 的随机数，String.format("%06d", ...) 保证左补零到6位
        String code = String.format("%06d", new Random().nextInt(999999));

        // ----- 验证码和发送锁写入Redis -----
        // 验证码Key，5分钟有效
        String codeKey = "admin:email:login:code:" + email;
        redisTemplate.opsForValue().set(codeKey, code, 5, TimeUnit.MINUTES);
        // 频率锁Key，1分钟有效（用于限制发送频率）
        redisTemplate.opsForValue().set(sendLockKey, "1", 1, TimeUnit.MINUTES);

        // ----- 发送邮件 -----
        try {
            // 创建MIME邮件消息对象
            MimeMessage message = mailSender.createMimeMessage();
            // MimeMessageHelper用于简化邮件构建，参数：消息对象、是否multipart、字符编码
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
            // 设置发件人（邮箱地址 + 显示名称）
            helper.setFrom(FROM_EMAIL, "StarMate管理平台");
            // 设置收件人
            helper.setTo(email);
            // 设置邮件主题
            helper.setSubject("管理员登录验证码");
            // 设置邮件正文（纯文本模式，false表示非HTML）
            helper.setText("您的验证码是：" + code + "，5分钟内有效，请妥善保管。", false);
            // 执行邮件发送
            mailSender.send(message);
            return AjaxResult.success("验证码已发送至您的邮箱，请查收");
        } catch (MessagingException | UnsupportedEncodingException e) {
            // ----- 邮件发送失败，回滚Redis中的验证码和锁记录 -----
            redisTemplate.delete(codeKey);
            redisTemplate.delete(sendLockKey);
            return AjaxResult.error("验证码发送失败：" + e.getMessage());
        }
    }

    /**
     * 管理员邮箱验证码登录
     *
     * <p>用户输入邮箱和收到的验证码进行登录。校验通过后生成 Token 并返回用户信息。
     *
     * <p><b>处理流程：</b>
     * <ol>
     *   <li>参数校验：邮箱和验证码均不能为空</li>
     *   <li>从 Redis 中取出之前存储的验证码并与用户输入的验证码比对（区分大小写）</li>
     *   <li>通过邮箱查询管理员用户信息</li>
     *   <li>校验用户类型必须为管理员（"00" 或 "03"）</li>
     *   <li>校验账号状态必须为正常（status = "0"）</li>
     *   <li>调用 buildLoginResponse 生成 Token 并构建响应结果</li>
     * </ol>
     *
     * @param email 管理员邮箱地址
     * @param code  用户输入的6位验证码
     * @return AjaxResult：成功时包含 token、userId、userName、nickName
     */
    @ApiOperation("管理员邮箱验证码登录")
    @PostMapping("/emailLogin")
    public AjaxResult emailLogin(@RequestParam String email, @RequestParam String code) {
        // 参数校验：邮箱和验证码均不能为空
        if (StringUtils.isEmpty(email) || StringUtils.isEmpty(code)) {
            return AjaxResult.error("邮箱和验证码不能为空");
        }

        // ----- 从Redis中获取验证码并校验 -----
        String codeKey = "admin:email:login:code:" + email;
        String cacheCode = redisTemplate.opsForValue().get(codeKey);
        if (cacheCode == null) {
            // Redis中无此验证码：可能已过期（5分钟）或从未发送
            return AjaxResult.error("验证码已过期，请重新获取");
        }
        // 比对验证码（trim去除可能的空格）
        if (!cacheCode.equals(code.trim())) {
            return AjaxResult.error("验证码错误，请核对后重试");
        }

        // ----- 查询管理员用户信息 -----
        SysUser user = userService.selectUserByEmail(email);
        if (user == null) {
            return AjaxResult.error("该邮箱未注册管理员账号");
        }
        // 校验用户类型：00=超级管理员，03=普通管理员，其他类型不允许登录管理后台
        if (!"00".equals(user.getUserType()) && !"03".equals(user.getUserType())) {
            return AjaxResult.error("该账号无管理员权限");
        }
        // 校验账号状态："1"表示已停用
        if ("1".equals(user.getStatus())) {
            return AjaxResult.error("该管理员账号已被禁用");
        }

        // ----- 生成Token并构建登录成功响应 -----
        return buildLoginResponse(user, codeKey);
    }

    // ==================== 用户名密码登录 ====================

    /**
     * 管理员用户名密码登录
     *
     * <p>传统的表单登录方式，使用用户名和密码进行身份验证。
     *
     * <p><b>处理流程：</b>
     * <ol>
     *   <li>参数校验：用户名和密码均不能为空</li>
     *   <li>通过用户名查询用户信息</li>
     *   <li>校验用户类型必须为管理员（"00" 或 "03"）</li>
     *   <li>校验账号状态必须为正常（status = "0"）</li>
     *   <li>明文比对密码（生产环境建议升级为 BCrypt/SCrypt 等哈希比对）</li>
     *   <li>创建 LoginUser 对象并调用 TokenService 生成 Token</li>
     *   <li>构建包含 token、userId、userName、nickName 的响应结果</li>
     * </ol>
     *
     * <p><b>安全提示</b>：当前使用明文密码比对，存在安全风险。生产环境应：
     * <ul>
     *   <li>密码存储使用 BCryptPasswordEncoder 进行哈希加盐</li>
     *   <li>密码比对使用 BCryptPasswordEncoder.matches(rawPassword, encodedPassword)</li>
     *   <li>传输层使用 HTTPS 加密，防止密码被中间人截获</li>
     *   <li>登录失败时返回统一错误信息（"用户名或密码错误"），不区分是用户不存在还是密码错误，防止用户枚举攻击</li>
     * </ul>
     *
     * @param userName 管理员用户名
     * @param password 管理员密码（明文，需通过HTTPS传输）
     * @return AjaxResult：成功时包含 token、userId、userName、nickName
     */
    @ApiOperation("管理员账号密码登录")
    @PostMapping("/login")
    public AjaxResult login(@RequestParam String userName, @RequestParam String password) {
        // 参数校验：用户名和密码均不能为空
        if (StringUtils.isEmpty(userName) || StringUtils.isEmpty(password)) {
            return AjaxResult.error("用户名和密码不能为空");
        }

        // ----- 根据用户名查询用户 -----
        SysUser user = userService.selectUserByUserName(userName);
        // 安全考虑：用户不存在或密码错误均返回相同提示，防止用户名枚举
        if (user == null) {
            return AjaxResult.error("用户名或密码错误");
        }

        // ----- 验证用户类型为管理员（00=超级管理员，03=普通管理员） -----
        if (!"00".equals(user.getUserType()) && !"03".equals(user.getUserType())) {
            return AjaxResult.error("该账号无管理员权限");
        }

        // ----- 检查账号状态（"1"=停用） -----
        if ("1".equals(user.getStatus())) {
            return AjaxResult.error("该管理员账号已被禁用");
        }

        // ----- 验证密码 -----
        // 注意：当前为明文比对，生产环境必须替换为BCrypt等加密方式
        // 示例：passwordEncoder.matches(password, user.getPassword())
        if (!password.equals(user.getPassword())) {
            return AjaxResult.error("用户名或密码错误");
        }

        // ----- 创建登录用户模型并生成Token -----
        LoginUser loginUser = new LoginUser();
        loginUser.setUserId(user.getUserId());      // 用户ID
        loginUser.setUser(user);                     // 完整的用户信息实体
        loginUser.setUsername(user.getUserName());   // 登录用户名
        String token = tokenService.createToken(loginUser);  // 调用TokenService生成UUID Token并存入Redis

        // ----- 构建并返回登录成功响应 -----
        return AjaxResult.success("登录成功")
                .put("token", token)           // 认证令牌，后续请求需在Header中携带
                .put("userId", user.getUserId())    // 用户ID
                .put("userName", user.getUserName()) // 用户名
                .put("nickName", user.getNickName()); // 用户昵称
    }

    // ==================== 登出 ====================

    /**
     * 管理员登出
     *
     * <p>从请求头的 Authorization 字段获取 Token，调用 TokenService 删除 Redis 中的 Token 记录，
     * 并清除 SecurityUtils 中的 ThreadLocal 安全上下文。
     *
     * <p>Token 参数标记为 required = false，即使不传 Token 也能正常返回"登出成功"，
     * 避免因 Token 已过期导致登出失败的用户体验问题。
     *
     * <p><b>登出后效果：</b>
     * <ul>
     *   <li>Redis 中该 Token 被删除，后续请求中携带该 Token 将无法通过认证</li>
     *   <li>当前线程的 SecurityUtils 上下文被清除，避免 ThreadLocal 内存泄漏</li>
     * </ul>
     *
     * @param token 当前登录令牌，从 HTTP 请求头 Authorization 字段提取，允许为空
     * @return AjaxResult：始终返回"登出成功"
     */
    @ApiOperation("管理员登出")
    @PostMapping("/logout")
    public AjaxResult logout(@RequestHeader(value = "Authorization", required = false) String token) {
        // Token非空时才执行删除操作（Token可能已过期，或请求头未携带）
        if (StringUtils.isNotEmpty(token)) {
            // 从Redis中删除Token，使其立即失效
            tokenService.removeToken(token);
            // 清除当前线程的SecurityUtils安全上下文
            SecurityUtils.clear();
        }
        return AjaxResult.success("登出成功");
    }

    // ==================== 私有方法 ====================

    /**
     * 构建登录成功响应（邮箱验证码登录专用）
     *
     * <p>封装了邮箱验证码登录成功后的通用处理逻辑：
     * <ol>
     *   <li>创建 LoginUser 对象，设置用户ID、用户实体、用户名</li>
     *   <li>调用 TokenService.createToken() 生成 Token 并写入 Redis</li>
     *   <li>删除 Redis 中的验证码（防止重放攻击，确保验证码一次性使用）</li>
     *   <li>构建并返回包含 Token 和用户基本信息的 AjaxResult</li>
     * </ol>
     *
     * @param user    已通过验证的管理员用户实体
     * @param codeKey Redis 中验证码的 Key，用于登录成功后删除验证码
     * @return 包含 token、userId、userName、nickName 的成功响应
     */
    private AjaxResult buildLoginResponse(SysUser user, String codeKey) {
        // 创建登录用户模型
        LoginUser loginUser = new LoginUser();
        loginUser.setUserId(user.getUserId());      // 用户ID
        loginUser.setUser(user);                     // 完整的用户信息实体
        loginUser.setUsername(user.getUserName());   // 登录用户名
        // 调用TokenService生成UUID Token并存入Redis
        String token = tokenService.createToken(loginUser);

        // 删除Redis中的验证码，确保一次性使用，防止重放攻击
        redisTemplate.delete(codeKey);

        // 构建并返回登录成功响应
        return AjaxResult.success("登录成功")
                .put("token", token)           // 认证令牌
                .put("userId", user.getUserId())    // 用户ID
                .put("userName", user.getUserName()) // 用户名
                .put("nickName", user.getNickName()); // 用户昵称
    }
}
