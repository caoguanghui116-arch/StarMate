package com.ruoyi.system.service;

import com.ruoyi.common.core.domain.entity.SysUser;

/**
 * 系统用户服务接口（RuoYi兼容层）
 *
 * @author StarMate
 */
public interface ISysUserService {

    /**
     * 根据邮箱查询用户
     *
     * @param email 用户邮箱
     * @return 用户对象，未找到返回null
     */
    SysUser selectUserByEmail(String email);

    /**
     * 根据用户名查询用户
     *
     * @param userName 用户名
     * @return 用户对象，未找到返回null
     */
    SysUser selectUserByUserName(String userName);

    /**
     * 根据用户ID查询用户
     *
     * @param userId 用户ID
     * @return 用户对象，未找到返回null
     */
    SysUser selectUserById(Long userId);
}
