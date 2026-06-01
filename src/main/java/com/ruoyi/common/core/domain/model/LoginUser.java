package com.ruoyi.common.core.domain.model;

import lombok.Data;

/**
 * 登录用户信息模型（RuoYi兼容层）
 * 封装登录成功后存储在令牌中的用户信息
 *
 * @author StarMate
 */
@Data
public class LoginUser {

    /** 用户ID */
    private Long userId;

    /** 部门ID */
    private Long deptId;

    /** 用户对象 */
    private com.ruoyi.common.core.domain.entity.SysUser user;

    /** 用户名 */
    private String username;

    /** 登录时间 */
    private Long loginTime;

    /** 过期时间 */
    private Long expireTime;

    /** 权限列表 */
    private java.util.Set<String> permissions;

    /** 角色列表 */
    private java.util.Set<String> roles;

    /** 令牌 */
    private String token;
}
