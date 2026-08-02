package com.mashang.starmate.common.utils;

import org.mybatis.logging.Logger;
import org.mybatis.logging.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class MyExpressionUtil {

    public boolean myAuthority(String authority) {

        // 获取当前用户权限
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        // 获取到登录的用户
        LoginUser loginUser = (LoginUser) authentication.getPrincipal();
        // 获取用户权限
        List<String> permissions = loginUser.getPermissions();

        System.out.println(permissions);
        //判断用户权限集合中是否存在对应的权限
        return permissions.contains(authority);

    }
}
