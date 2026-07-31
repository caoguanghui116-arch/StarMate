package com.mashang.starmate.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.util.Date;

/**
 * 系统用户实体类（自定义版本）
 * 映射数据库表：sys_user（系统用户表）
 * 注意：与SysUser类字段几乎相同，可能是为特定业务场景定制的用户实体
 * 用于管理系统的用户账号信息，包括用户名、密码、联系方式、状态等
 *
 * @author StarMate
 */
@Data
public class  MySysUser {

    /**
     * 用户ID（主键）
     * MyBatis Plus注解：@TableId(type = IdType.AUTO) — 主键自增策略
     */
    @TableId(type = IdType.AUTO)
    private Long userId;

    /**
     * 部门ID
     * 关联部门表，标识用户所属的部门
     */
    private Long deptId;

    /**
     * 用户账号
     * 必填。用户的登录账号名，唯一
     */
    private String userName;

    /**
     * 用户昵称
     * 用户的显示名称
     */
    private String nickName;

    /**
     * 用户类型
     * 取值范围：00=系统用户, 01=学员, 02=教练, 03=管理员
     * 用于区分不同角色的用户
     */
    private String userType;

    /**
     * 邮箱
     * 用户的电子邮箱地址
     */
    private String email;

    /**
     * 手机号
     * 用户的手机号码
     */
    private String phonenumber;

    /**
     * 性别
     * 取值范围：0=男, 1=女, 2=未知
     */
    private String sex;

    /**
     * 头像地址
     * 用户头像图片的URL路径
     */
    private String avatar;

    /**
     * 密码
     * 必填。用户登录密码（加密存储）
     */
    private String password;

    /**
     * 账号状态
     * 取值范围：0=正常（可用）, 1=停用（禁用）
     * 默认值：0
     */
    private String status;

    /**
     * 删除标志
     * 取值范围：0=存在（未删除）, 2=已删除
     * 默认值：0
     */
    private String delFlag;

    /**
     * 最后登录IP
     * 用户最后一次登录系统的IP地址
     */
    private String loginIp;

    /**
     * 最后登录时间
     * 用户最后一次登录系统的日期时间
     */
    private Date loginDate;

    /**
     * 创建者
     * 创建该用户的用户名
     */
    private String createBy;

    /**
     * 创建时间
     * 用户账号创建的时间
     */
    private Date createTime;

    /**
     * 更新者
     * 最后更新该用户信息的用户名
     */
    private String updateBy;

    /**
     * 更新时间
     * 用户信息最后更新的时间
     */
    private Date updateTime;

    /**
     * 备注
     * 用户的补充说明信息
     */
    private String remark;
}
