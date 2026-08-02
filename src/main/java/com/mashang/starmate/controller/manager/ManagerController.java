package com.mashang.starmate.controller.manager;

import com.mashang.starmate.common.vo.R;
import com.mashang.starmate.domain.param.manager.query.LoginUserQuery;
import com.mashang.starmate.service.manager.ISysUserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@Tag(name = "管理员登陆")
@RestController
@RequestMapping("/manager")
public class ManagerController {

    /** 用户服务接口，实际注入的是 UserServiceImpl */
    @Autowired
    private ISysUserService userService;

    /**
     * 用户登录
     *
     * 接收用户名和密码，调用 Service 层完成以下流程：
     * 1. AuthenticationManager.authenticate() 执行 BCrypt 密码比对
     * 2. 认证通过后签发 JWT 令牌
     * 3. 将用户会话信息写入 Redis（供 Gateway 校验）
     *
     * @param user 登录请求体，包含 username 和 password 字段
     * @return 统一响应体，data 字段为 JWT 令牌字符串
     */
    @Operation(summary = "用户登录")
    @PostMapping("/login")
    public R<?> login(@RequestBody @Validated LoginUserQuery user) {
        return R.ok(userService.login(user));
    }
}
