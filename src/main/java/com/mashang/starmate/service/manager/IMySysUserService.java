package com.mashang.starmate.service.manager;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.MySysUser;
import com.mashang.starmate.domain.vo.manager.ProfileInfoVO;

/**
 * 系统用户管理服务接口
 *
 * <p>业务领域：系统用户信息管理</p>
 * <p>主要职责：查询系统用户（管理员）的个人资料信息</p>
 *
 * @author StarMate
 */
public interface IMySysUserService extends IService<MySysUser> {

    /**
     * 根据用户ID查询管理员个人资料信息
     *
     * @param userId 系统用户ID
     * @return 管理员个人资料（昵称、头像等），若不存在则返回 null
     */
    ProfileInfoVO selectByuserId(Long userId);


}
