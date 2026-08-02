package com.mashang.starmate.common.config;

import com.mashang.starmate.filter.JWTFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.AccessDeniedHandlerImpl;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * Spring Security 核心配置类（SpringBoot 3.x + Security 6）。
 *
 * 安全策略：
 * 1. 基于 JWT 的无状态认证 —— 不依赖服务端 Session，每次请求携带 Token
 * 2. BCrypt 密码加密 —— 相同的明文每次加密结果不同，抵御彩虹表攻击
 * 3. 角色权限控制 —— admin / referee / athlete 三级权限，接口级别隔离
 * 4. 白名单机制 —— 登录、注册、API 文档允许匿名访问
 *
 * 架构说明：
 * - 鉴权分为两级：Gateway（统一校验 JWT 合法性） + user-service（细粒度角色权限）
 * - Gateway 负责"你是谁"，user-service 负责"你能做什么"
 */
@Configuration
@EnableWebSecurity
@EnableMethodSecurity  // 开启 @PreAuthorize / @PostAuthorize 方法级鉴权（prePostEnabled 默认 true）
public class SecurityConfig {

    @Autowired
    private JWTFilter jwtFilter;

    /**
     * 密码编码器 —— BCrypt 单向哈希算法。
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * 将 AuthenticationManager 暴露为 Spring Bean。
     * 用于 UserServiceImpl.login() 中手动调用 authenticate()
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }

    /**
     * HTTP 安全过滤链 —— 核心规则定义
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                // CSRF：JWT 无状态架构不需要 CSRF Token（非 Cookie 鉴权）
                .csrf(csrf -> csrf.disable())

                // 会话管理：不创建 HttpSession，每次请求独立校验 JWT
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                // URL 权限配置
                .authorizeHttpRequests(auth -> auth
                        // 白名单：登录、注册（匿名访问）
                        .requestMatchers("/manager/login", "/user/register","/student/sendEmailCode","/student/emailLogin").permitAll()
                        // 白名单：API 文档
                        .requestMatchers("/doc.html", "/swagger-ui.html", "/swagger-resources/**",
                                "/webjars/**", "/v2/api-docs/**", "/v3/api-docs/**").permitAll()
                        // 管理员专属
                        .requestMatchers("/system/**").hasAuthority("admin")
                        // 裁判 & 管理员
                        .requestMatchers("/usercenter/**").hasAnyAuthority("admin", "referee")
                        // 其他接口：需要已认证
                        .anyRequest().authenticated()
                )


                // JWT 过滤器在账号密码认证之前执行
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
