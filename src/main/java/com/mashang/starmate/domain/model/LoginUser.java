package com.mashang.starmate.domain.model;

import com.mashang.starmate.domain.entity.SysUser;
import lombok.Data;

import java.util.Set;

/**
 * 登录用户信息模型
 * 用于封装用户登录成功后的会话信息
 * 包含用户基本信息、权限列表、角色列表和JWT令牌等
 * 此对象通常存储在Redis缓存中，用于后续请求的身份验证和权限校验
 *
 * @author StarMate
 */
@Data
public class LoginUser {

    /**
     * 用户ID
     * 当前登录用户的唯一标识
     */
    private Long userId;

    /**
     * 部门ID
     * 当前登录用户所属的部门ID
     */
    private Long deptId;

    /**
     * 用户对象
     * 完整的系统用户实体信息（SysUser对象）
     */
    private SysUser user;

    /**
     * 用户名
     * 当前登录用户的登录账号名
     */
    private String username;

    /**
     * 登录时间
     * 用户登录的时间戳（毫秒值）
     */
    private Long loginTime;

    /**
     * 过期时间
     * 登录会话（Token）的过期时间戳（毫秒值）
     * 超过此时间后，需要重新登录
     */
    private Long expireTime;

    /**
     * 权限列表
     * 当前用户拥有的所有权限标识集合
     * 如：{"system:user:list", "driving:student:add", "driving:appointment:query"}
     * 格式通常为"模块:实体:操作"
     */
    private Set<String> permissions;

    /**
     * 角色列表
     * 当前用户拥有的角色标识集合
     * 如：{"admin", "instructor", "student"}
     */
    private Set<String> roles;

    /**
     * 令牌（JWT Token）
     * 用户登录成功后颁发的JWT令牌字符串
     * 客户端后续请求需在Authorization头中携带此令牌
     */
    private String token;
}
