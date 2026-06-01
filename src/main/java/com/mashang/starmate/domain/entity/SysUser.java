package com.mashang.starmate.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.util.Date;

/**
 * 系统用户实体
 * 映射数据库表：sys_user（系统用户表）
 * MyBatis Plus注解：@TableId(type = IdType.AUTO) — 主键自增策略
 * 用于管理系统的所有用户账号，包括管理员、教练、学员等各类角色
 *
 * @author StarMate
 */
@Data
public class SysUser {

    /**
     * 用户ID（主键）
     * MyBatis Plus注解：@TableId(type = IdType.AUTO) — 主键自增策略
     * 用户的唯一标识
     */
    @TableId(type = IdType.AUTO)
    private Long userId;

    /**
     * 部门ID
     * 关联部门表(sys_dept)，标识用户所属的部门
     */
    private Long deptId;

    /**
     * 用户账号
     * 必填。用户的登录账号名，全局唯一
     */
    private String userName;

    /**
     * 用户昵称
     * 用户的显示名称，可以不同于账号名
     */
    private String nickName;

    /**
     * 用户类型
     * 必填。标识用户的角色类型
     * 取值范围：00=系统用户（内部管理员）, 01=学员, 02=教练, 03=管理员
     * 用于权限控制和功能菜单展示
     */
    private String userType;

    /**
     * 邮箱
     * 用户的电子邮箱地址，可用于找回密码
     */
    private String email;

    /**
     * 手机号
     * 用户的手机号码，可用于短信通知和登录验证
     */
    private String phonenumber;

    /**
     * 性别
     * 取值范围：0=男, 1=女, 2=未知
     * 默认值：2
     */
    private String sex;

    /**
     * 头像地址
     * 用户头像图片的存储路径或URL
     */
    private String avatar;

    /**
     * 密码
     * 必填。用户登录密码，存储时经过BCrypt/MD5加密
     */
    private String password;

    /**
     * 帐号状态
     * 取值范围：0=正常（可用）, 1=停用（禁用）
     * 默认值：0
     * 停用后用户无法登录系统
     */
    private String status;

    /**
     * 删除标志
     * 软删除标识
     * 取值范围：0=存在（未删除）, 2=已删除
     * 默认值：0
     */
    private String delFlag;

    /**
     * 最后登录IP
     * 用户最后一次成功登录系统时的客户端IP地址
     */
    private String loginIp;

    /**
     * 最后登录时间
     * 用户最后一次成功登录系统的日期时间
     */
    private Date loginDate;

    /**
     * 创建者
     * 创建该用户账号的操作人用户名
     */
    private String createBy;

    /**
     * 创建时间
     * 用户账号的创建时间，由系统自动填充
     */
    private Date createTime;

    /**
     * 更新者
     * 最后修改该用户信息的操作人用户名
     */
    private String updateBy;

    /**
     * 更新时间
     * 用户信息最后更新的时间，由系统自动填充
     */
    private Date updateTime;

    /**
     * 备注
     * 用户的补充说明或备注信息
     */
    private String remark;
}
