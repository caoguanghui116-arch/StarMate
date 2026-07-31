package com.mashang.starmate.service.impl.manager;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mashang.starmate.domain.entity.MashangSysRole;
import com.mashang.starmate.mapper.manager.MashangSysRoleMapper;
import com.mashang.starmate.service.manager.IMashangSysRoleService;
import org.springframework.stereotype.Service;

/**
 * 系统角色管理服务实现
 *
 * <p>实现背景：</p>
 * <ul>
 *   <li>Bean名称为 mashangSysRoleService，用于与框架原有的 SysRoleService 区分避免冲突</li>
 *   <li>继承 MyBatis Plus ServiceImpl，自动获得通用CRUD方法</li>
 * </ul>
 * <p>当前无自定义业务逻辑，所有操作直接委托给 MashangSysRoleMapper</p>
 *
 * @author StarMate
 */
// 指定唯一的 Bean 名称，解决和原有 SysRoleService 的冲突
@Service("mashangSysRoleService")
// 继承 ServiceImpl，泛型对应 Mapper 和实体类
public class MashangSysRoleServiceImpl extends ServiceImpl<MashangSysRoleMapper, MashangSysRole>
        implements IMashangSysRoleService {

}
