package com.mashang.starmate.service.manager;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.MySysUser;
import com.mashang.starmate.domain.vo.manager.ProfileInfoVO;

public interface IMySysUserService extends IService<MySysUser> {
    //查询管理员信息
    ProfileInfoVO selectByuserId(Long userId);
}
