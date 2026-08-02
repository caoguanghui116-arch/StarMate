package com.mashang.starmate.mapper.manager;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.mashang.starmate.domain.entity.SysUser;
import com.mashang.starmate.domain.vo.manager.ProfileInfoVO;

public interface SysUserMapper extends BaseMapper<SysUser> {

    //查询管理员信息
    ProfileInfoVO selectByuserId(Long userId);
}
