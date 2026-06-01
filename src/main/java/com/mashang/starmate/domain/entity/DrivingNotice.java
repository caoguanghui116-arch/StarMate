package com.mashang.starmate.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.util.Date;

/**
 * 驾校通知公告实体类
 * 映射数据库表：driving_notice（通知公告表）
 * 用于管理系统发送给学员或教练的通知公告信息
 *
 * @author StarMate
 */
@Data
public class DrivingNotice {

    /**
     * 通知ID（主键）
     * MyBatis Plus注解：@TableId(type = IdType.AUTO) — 主键自增策略
     */
    @TableId(type = IdType.AUTO)
    private Long noticeId;

    /**
     * 通知类型ID
     * 关联通知类型表或字典表，标识通知的分类
     * 如：系统通知、考试通知、预约通知、缴费通知等
     */
    private Long typeId;

    /**
     * 用户ID
     * 关联系统用户表(sys_user)，标识通知的发送者或目标用户
     * 为空表示发送给所有用户
     */
    private Long userId;

    /**
     * 角色ID
     * 关联角色表(sys_role)，标识通知的目标角色
     * 用于按角色筛选通知接收人，如仅发送给学员或教练
     */
    private Long roleId;

    /**
     * 通知标题
     * 必填。通知公告的标题
     */
    private String title;

    /**
     * 通知内容
     * 必填。通知公告的正文内容，支持富文本
     */
    private String text;

    /**
     * 发布时间
     * 通知公告的发布/创建时间
     */
    private Date publishTime;

    /**
     * 删除标志
     * 取值范围：0=正常（未删除）, 2=已删除
     * 默认值：0
     */
    private String delFlag;

    /**
     * 通知状态
     * 取值范围：0=草稿, 1=已发布, 2=已撤回
     * 默认值：0
     */
    private String status;

    /**
     * 标题图片
     * 通知公告标题配图的URL路径
     */
    private String titlePhoto;
}
