package com.mashang.starmate.service.impl.manager;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.mashang.starmate.common.utils.LoginUser;
import com.mashang.starmate.domain.entity.SysUser;
import com.mashang.starmate.mapper.MenuMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private SysUserServiceImpl service;

    @Autowired
    private MenuMapper menuMapper;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        // 查询到对应的用户
        wrapper.eq(SysUser::getUserName, username);
        SysUser user = service.getOne(wrapper);
        // 判断用户是否为空
        if (Objects.isNull(user)) {
            throw new RuntimeException("用户不存在");
        }

        // 获取用户权限
        List<String> permissions = menuMapper.queryPermissionByUserId(user.getUserId());
// UserDetails是一个接口，所以先去创建一个实现类
// 调用刚刚封装的那个构造函数传入用户的权限信息
        return new LoginUser(user,permissions);
        // 主要用来存储登录的用户的信息
    }
}
