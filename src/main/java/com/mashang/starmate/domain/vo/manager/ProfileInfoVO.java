package com.mashang.starmate.domain.vo.manager;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

/**
 * 个人中心用户信息VO
 * <p>
 * 用于管理端/教练端个人中心页面展示当前登录用户的个人信息，
 * 包含基础用户信息和登录相关信息。
 * 对应接口：管理端-个人中心-获取用户信息。
 * </p>
 *
 * @author StarMate
 */
@Data
public class ProfileInfoVO {
    // ========== 基础用户信息 ==========

    /** 用户唯一标识ID */
    private Long userId;

    /** 用户登录名 */
    private String userName;

    /** 用户昵称 */
    private String nickName;

    /** 用户手机号码 */
    private String phoneNumber;

    /** 用户邮箱地址 */
    private String email;

    // ========== 登录相关信息 ==========

    /** 用户头像URL */
    private String avatar;

    /** 用户角色名称 */
    private String roleName;

    /** 最近一次登录时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date loginDate;
}
