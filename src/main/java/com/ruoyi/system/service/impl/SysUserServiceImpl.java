package com.ruoyi.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.system.service.ISysUserService;
import com.mashang.starmate.mapper.manager.MySysUserMapper;
import com.mashang.starmate.domain.entity.MySysUser;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 系统用户服务实现
 * 通过MySysUserMapper查询sys_user表
 *
 * @author StarMate
 */
@Service
public class SysUserServiceImpl implements ISysUserService {

    @Autowired
    private MySysUserMapper mySysUserMapper;

    @Override
    public SysUser selectUserByEmail(String email) {
        LambdaQueryWrapper<MySysUser> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(MySysUser::getEmail, email)
                .eq(MySysUser::getDelFlag, "0");
        MySysUser mySysUser = mySysUserMapper.selectOne(wrapper);
        return convertToSysUser(mySysUser);
    }

    @Override
    public SysUser selectUserByUserName(String userName) {
        LambdaQueryWrapper<MySysUser> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(MySysUser::getUserName, userName)
                .eq(MySysUser::getDelFlag, "0");
        MySysUser mySysUser = mySysUserMapper.selectOne(wrapper);
        return convertToSysUser(mySysUser);
    }

    @Override
    public SysUser selectUserById(Long userId) {
        MySysUser mySysUser = mySysUserMapper.selectById(userId);
        return convertToSysUser(mySysUser);
    }

    /** 将MySysUser转换为SysUser */
    private SysUser convertToSysUser(MySysUser source) {
        if (source == null) {
            return null;
        }
        SysUser target = new SysUser();
        BeanUtils.copyProperties(source, target);
        return target;
    }
}
