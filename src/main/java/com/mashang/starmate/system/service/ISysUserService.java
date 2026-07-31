package com.mashang.starmate.system.service;

import com.mashang.starmate.common.vo.AjaxResult;
import com.mashang.starmate.domain.entity.SysUser;
import com.mashang.starmate.domain.param.manager.query.LoginUserQuery;

/**
 * 系统用户服务接口
 *
 * <p>定义系统用户（管理员）查询的统一抽象层，供 Controller 层（如登录控制器）调用。
 * 该接口位于 system 服务模块中，是系统管理域的核心接口之一。
 *
 * <p>设计说明：
 * <ul>
 *   <li>该接口返回的是统一的 {@link SysUser} 领域实体，而非数据库实体 MySysUser，
 *       这样做可以隔离数据库表结构与业务层的直接耦合，便于后续数据库表结构变更时只修改实现类</li>
 *   <li>所有查询方法只返回未逻辑删除（delFlag = '0'）的用户，由实现类通过 MyBatis-Plus 条件构造器保证</li>
 *   <li>接口方法返回 null 表示未查询到匹配记录，调用方需显式判空处理</li>
 * </ul>
 *
 * @author StarMate
 */
public interface ISysUserService {

    /**
     * 根据邮箱地址查询系统用户
     *
     * <p>用于管理员邮箱验证码登录场景：用户输入邮箱和验证码后，通过邮箱查找对应的管理员账号。
     * 仅返回未逻辑删除（delFlag = '0'）的有效用户。
     *
     * @param email 用户注册的邮箱地址，不为空
     * @return 匹配的 SysUser 对象（已经过 MySysUser → SysUser 转换），若未找到则返回 null
     */
    SysUser selectUserByEmail(String email);

    /**
     * 根据用户名查询系统用户
     *
     * <p>用于管理员用户名密码登录场景：用户输入用户名和密码后，通过用户名查找对应的管理员账号。
     * 仅返回未逻辑删除（delFlag = '0'）的有效用户。
     *
     * @param userName 用户登录名，不为空
     * @return 匹配的 SysUser 对象（已经过 MySysUser → SysUser 转换），若未找到则返回 null
     */
    SysUser selectUserByUserName(String userName);

    /**
     * 根据用户ID查询系统用户
     *
     * <p>通过用户主键ID进行精确查询，可用于Token校验后获取当前登录用户的详细信息。
     * 由于是按主键查询，不会附加额外的逻辑删除过滤条件（主键唯一，直接命中）。
     *
     * @param userId 用户主键ID
     * @return 匹配的 SysUser 对象（已经过 MySysUser → SysUser 转换），若未找到则返回 null
     */
    SysUser selectUserById(Long userId);

    //管理员登陆
    AjaxResult login(LoginUserQuery user);
}
