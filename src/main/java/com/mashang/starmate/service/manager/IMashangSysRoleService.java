package com.mashang.starmate.service.manager;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.MashangSysRole;

/**
 * 系统角色管理服务接口
 *
 * <p>业务领域：系统角色与权限管理</p>
 * <p>主要职责：管理系统中的角色定义（如管理员、教练、学员等角色）</p>
 * <p>注意：Bean名称为 mashangSysRoleService，用于与框架原有的 SysRoleService 区分</p>
 * <p>继承 MyBatis Plus IService 获得通用增删改查能力</p>
 *
 * @author StarMate
 */
public interface IMashangSysRoleService extends IService<MashangSysRole> {

}
