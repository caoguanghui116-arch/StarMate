package com.mashang.starmate.service.manager;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.common.vo.AjaxResult;
import com.mashang.starmate.domain.entity.SysUser;
import com.mashang.starmate.domain.param.manager.query.LoginUserQuery;
import com.mashang.starmate.domain.vo.manager.ProfileInfoVO;

public interface ISysUserService extends IService<SysUser> {

    /**
     * 根据用户ID查询管理员个人资料信息
     *
     * @param userId 系统用户ID
     * @return 管理员个人资料（昵称、头像等），若不存在则返回 null
     */
    ProfileInfoVO selectByuserId(Long userId);


    /**
     * 根据邮箱地址查询系统用户
     *
     * <p>用于管理员邮箱验证码登录场景：用户输入邮箱和验证码后，通过邮箱查找对应的管理员账号。
     * 仅返回未逻辑删除（delFlag = '0'）的有效用户。
     *
     * @param email 用户注册的邮箱地址，不为空
     * @return 匹配的 SysUser 对象（已经过 SysUser → SysUser 转换），若未找到则返回 null
     */
    SysUser selectUserByEmail(String email);

    /**
     * 根据用户名查询系统用户
     *
     * <p>用于管理员用户名密码登录场景：用户输入用户名和密码后，通过用户名查找对应的管理员账号。
     * 仅返回未逻辑删除（delFlag = '0'）的有效用户。
     *
     * @param userName 用户登录名，不为空
     * @return 匹配的 SysUser 对象（已经过 SysUser → SysUser 转换），若未找到则返回 null
     */
    SysUser selectUserByUserName(String userName);

    /**
     * 根据用户ID查询系统用户
     *
     * <p>通过用户主键ID进行精确查询，可用于Token校验后获取当前登录用户的详细信息。
     * 由于是按主键查询，不会附加额外的逻辑删除过滤条件（主键唯一，直接命中）。
     *
     * @param userId 用户主键ID
     * @return 匹配的 SysUser 对象（已经过 SysUser → SysUser 转换），若未找到则返回 null
     */
    SysUser selectUserById(Long userId);

    //管理员登陆
    AjaxResult login(LoginUserQuery user);
}
