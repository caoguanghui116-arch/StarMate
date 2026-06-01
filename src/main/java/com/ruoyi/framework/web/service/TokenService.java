package com.ruoyi.framework.web.service;

import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * Token服务（RuoYi兼容层）
 * 基于Redis的令牌生成、验证和刷新
 *
 * @author StarMate
 */
@Component
public class TokenService {

    @Autowired
    private StringRedisTemplate redisTemplate;

    /** 令牌有效期（分钟），默认720分钟 */
    @Value("${token.expireTime:720}")
    private int expireTime;

    /** 令牌自定义标识 */
    @Value("${token.header:Authorization}")
    private String tokenHeader;

    /** 令牌密钥 */
    @Value("${token.secret:abcdefghijklmnopqrstuvwxyz}")
    private String secret;

    /** Redis中令牌键前缀 */
    private static final String TOKEN_PREFIX = "login:token:";

    /**
     * 创建令牌并将登录用户信息存入Redis
     *
     * @param loginUser 登录用户信息
     * @return 生成的令牌字符串
     */
    public String createToken(LoginUser loginUser) {
        String token = UUID.randomUUID().toString().replace("-", "");
        loginUser.setToken(token);
        loginUser.setLoginTime(System.currentTimeMillis());
        loginUser.setExpireTime(System.currentTimeMillis() + expireTime * 60 * 1000L);

        // 将用户信息存入Redis
        String userKey = TOKEN_PREFIX + token;
        redisTemplate.opsForValue().set(userKey, String.valueOf(loginUser.getUserId()), expireTime, TimeUnit.MINUTES);

        // 设置当前用户上下文
        SecurityUtils.setUserId(loginUser.getUserId());
        SecurityUtils.setUsername(loginUser.getUsername());

        return token;
    }

    /**
     * 根据令牌获取用户ID
     *
     * @param token 令牌字符串
     * @return 用户ID，令牌无效返回null
     */
    public Long getUserIdByToken(String token) {
        if (token == null || token.isEmpty()) {
            return null;
        }
        String userKey = TOKEN_PREFIX + token;
        String userIdStr = redisTemplate.opsForValue().get(userKey);
        if (userIdStr == null) {
            return null;
        }
        // 刷新令牌过期时间
        redisTemplate.expire(userKey, expireTime, TimeUnit.MINUTES);
        return Long.valueOf(userIdStr);
    }

    /**
     * 删除令牌（登出时调用）
     *
     * @param token 令牌字符串
     */
    public void removeToken(String token) {
        if (token != null && !token.isEmpty()) {
            redisTemplate.delete(TOKEN_PREFIX + token);
        }
    }
}
