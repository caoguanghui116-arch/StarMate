package com.mashang.starmate.mapper;

import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MenuMapper {
    // 通过用户ID去连表查询对应的权限信息
    List<String> queryPermissionByUserId(Long userId);
}
