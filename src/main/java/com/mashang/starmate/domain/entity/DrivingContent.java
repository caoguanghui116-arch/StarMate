package com.mashang.starmate.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

/**
 * 驾校学习内容实体类
 * 映射数据库表：driving_content（学习内容表）
 * 用于管理具体的学习内容，包括教学视频、文字说明、图片等多媒体教学资料
 *
 * @author StarMate
 */
@Data
public class DrivingContent {

    /**
     * 内容ID（主键）
     * MyBatis Plus注解：@TableId(type = IdType.AUTO) — 主键自增策略
     */
    @TableId(type = IdType.AUTO)
    private Long contentId;

    /**
     * 标签ID
     * MyBatis Plus注解：@TableField("lable_id") — 映射数据库字段为lable_id（注意拼写）
     * 关联标签表(driving_label)，用于内容分类
     */
    @TableField("lable_id")
    private Long labelId;

    /**
     * 内容名称
     * 必填。学习内容的标题名称
     */
    private String contectName;

    /**
     * 课程内容
     * 学习内容的详细文字说明或教程
     */
    private String courseContect;

    /**
     * 教学视频
     * 教学视频文件的URL路径
     */
    private String ipstructionalVideo;

    /**
     * 视频说明
     * 教学视频的文字说明或字幕描述
     */
    private String videoExplain;

    /**
     * 内容时长
     * 该学习内容的预计学习时长，如"30分钟"
     */
    private String contentTime;

    /**
     * 删除标志
     * 取值范围：0=正常（未删除）, 2=已删除
     * 默认值：0
     */
    private String delFlag;
}
