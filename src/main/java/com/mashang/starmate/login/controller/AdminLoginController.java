package com.mashang.starmate.login.controller;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.framework.web.service.TokenService;
import com.ruoyi.system.service.ISysUserService;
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
 * 提供用户名密码登录、邮箱验证码发送和验证登录功能
 *
 * @author StarMate
 */
@Api(tags = "管理员登录管理")
@RestController
@RequestMapping("/admin")
public class AdminLoginController {

    @Autowired
    private JavaMailSender mailSender;

    @Autowired
    private StringRedisTemplate redisTemplate;

    @Autowired
    private ISysUserService userService;

    @Autowired
    private TokenService tokenService;

    /** 发件人邮箱地址（从配置文件读取） */
    @Value("${spring.mail.username}")
    private String FROM_EMAIL;

    // ==================== 邮箱验证码 ====================

    /**
     * 向管理员邮箱发送登录验证码
     * 验证码5分钟有效，同一邮箱1分钟内只能发送一次
     *
     * @param email 管理员邮箱地址
     * @return 发送结果
     */
    @ApiOperation("发送管理员验证码")
    @PostMapping("/sendEmailCode")
    public AjaxResult sendEmailCode(@RequestParam String email) {
        if (StringUtils.isEmpty(email)) {
            return AjaxResult.error("邮箱不能为空");
        }

        // 防刷：1分钟内只能发送一次
        String sendLockKey = "admin:email:send:lock:" + email;
        if (Boolean.TRUE.equals(redisTemplate.hasKey(sendLockKey))) {
            return AjaxResult.error("验证码发送过于频繁，请1分钟后再试");
        }

        // 生成6位数字验证码
        String code = String.format("%06d", new Random().nextInt(999999));

        // 验证码存入Redis，5分钟过期
        String codeKey = "admin:email:login:code:" + email;
        redisTemplate.opsForValue().set(codeKey, code, 5, TimeUnit.MINUTES);
        redisTemplate.opsForValue().set(sendLockKey, "1", 1, TimeUnit.MINUTES);

        // 发送邮件
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
            helper.setFrom(FROM_EMAIL, "StarMate管理平台");
            helper.setTo(email);
            helper.setSubject("管理员登录验证码");
            helper.setText("您的验证码是：" + code + "，5分钟内有效，请妥善保管。", false);
            mailSender.send(message);
            return AjaxResult.success("验证码已发送至您的邮箱，请查收");
        } catch (MessagingException | UnsupportedEncodingException e) {
            redisTemplate.delete(codeKey);
            redisTemplate.delete(sendLockKey);
            return AjaxResult.error("验证码发送失败：" + e.getMessage());
        }
    }

    /**
     * 管理员邮箱验证码登录
     *
     * @param email 管理员邮箱
     * @param code  验证码
     * @return 登录结果，成功时包含token
     */
    @ApiOperation("管理员邮箱验证码登录")
    @PostMapping("/emailLogin")
    public AjaxResult emailLogin(@RequestParam String email, @RequestParam String code) {
        if (StringUtils.isEmpty(email) || StringUtils.isEmpty(code)) {
            return AjaxResult.error("邮箱和验证码不能为空");
        }

        // 校验验证码
        String codeKey = "admin:email:login:code:" + email;
        String cacheCode = redisTemplate.opsForValue().get(codeKey);
        if (cacheCode == null) {
            return AjaxResult.error("验证码已过期，请重新获取");
        }
        if (!cacheCode.equals(code.trim())) {
            return AjaxResult.error("验证码错误，请核对后重试");
        }

        // 查询管理员用户
        SysUser user = userService.selectUserByEmail(email);
        if (user == null) {
            return AjaxResult.error("该邮箱未注册管理员账号");
        }
        if (!"00".equals(user.getUserType()) && !"03".equals(user.getUserType())) {
            return AjaxResult.error("该账号无管理员权限");
        }
        if ("1".equals(user.getStatus())) {
            return AjaxResult.error("该管理员账号已被禁用");
        }

        // 生成Token并返回
        return buildLoginResponse(user, codeKey);
    }

    // ==================== 用户名密码登录 ====================

    /**
     * 管理员用户名密码登录
     *
     * @param userName 用户名
     * @param password 密码
     * @return 登录结果，成功时包含token
     */
    @ApiOperation("管理员账号密码登录")
    @PostMapping("/login")
    public AjaxResult login(@RequestParam String userName, @RequestParam String password) {
        if (StringUtils.isEmpty(userName) || StringUtils.isEmpty(password)) {
            return AjaxResult.error("用户名和密码不能为空");
        }

        // 查询用户
        SysUser user = userService.selectUserByUserName(userName);
        if (user == null) {
            return AjaxResult.error("用户名或密码错误");
        }

        // 验证用户类型为管理员
        if (!"00".equals(user.getUserType()) && !"03".equals(user.getUserType())) {
            return AjaxResult.error("该账号无管理员权限");
        }

        // 检查账号状态
        if ("1".equals(user.getStatus())) {
            return AjaxResult.error("该管理员账号已被禁用");
        }

        // 验证密码（此处使用明文对比，生产环境建议使用BCrypt等加密方式）
        if (!password.equals(user.getPassword())) {
            return AjaxResult.error("用户名或密码错误");
        }

        // 生成Token并返回
        LoginUser loginUser = new LoginUser();
        loginUser.setUserId(user.getUserId());
        loginUser.setUser(user);
        loginUser.setUsername(user.getUserName());
        String token = tokenService.createToken(loginUser);

        return AjaxResult.success("登录成功")
                .put("token", token)
                .put("userId", user.getUserId())
                .put("userName", user.getUserName())
                .put("nickName", user.getNickName());
    }

    // ==================== 登出 ====================

    /**
     * 管理员登出
     *
     * @param token 当前登录令牌（从请求头获取）
     * @return 登出结果
     */
    @ApiOperation("管理员登出")
    @PostMapping("/logout")
    public AjaxResult logout(@RequestHeader(value = "Authorization", required = false) String token) {
        if (StringUtils.isNotEmpty(token)) {
            tokenService.removeToken(token);
            SecurityUtils.clear();
        }
        return AjaxResult.success("登出成功");
    }

    // ==================== 私有方法 ====================

    /** 构建登录成功响应 */
    private AjaxResult buildLoginResponse(SysUser user, String codeKey) {
        LoginUser loginUser = new LoginUser();
        loginUser.setUserId(user.getUserId());
        loginUser.setUser(user);
        loginUser.setUsername(user.getUserName());
        String token = tokenService.createToken(loginUser);

        // 删除验证码防止重复使用
        redisTemplate.delete(codeKey);

        return AjaxResult.success("登录成功")
                .put("token", token)
                .put("userId", user.getUserId())
                .put("userName", user.getUserName())
                .put("nickName", user.getNickName());
    }
}
