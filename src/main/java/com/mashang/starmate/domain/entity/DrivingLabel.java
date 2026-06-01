package com.mashang.starmate.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

/**
 * 驾校标签实体类
 * 映射数据库表：driving_label（学习标签表）
 * 用于管理学习内容的分类标签，方便对教学内容进行分组和检索
 * 注意：数据库表字段使用"lable"拼写（英语拼写变体）
 *
 * @author StarMate
 */
@Data
public class DrivingLabel {

    /**
     * 标签ID（主键）
     * MyBatis Plus注解：@TableId(value = "lable_id", type = IdType.AUTO)
     *   — 映射数据库主键字段为lable_id
     *   — 主键自增策略
     */
    @TableId(value = "lable_id", type = IdType.AUTO)
    private Long labelId;

    /**
     * 标签名称
     * MyBatis Plus注解：@TableField("lable_name") — 映射数据库字段为lable_name
     * 必填。标签的显示名称，如"基础操作"、"考试技巧"、"安全知识"等
     */
    @TableField("lable_name")
    private String labelName;

    /**
     * 删除标志
     * 取值范围：0=正常（未删除）, 2=已删除
     * 默认值：0
     */
    private String delFlag;

    /**
     * 课程ID
     * 关联课程表(driving_course)，标识该标签所属的课程
     */
    private Long courseId;

    /**
     * 课程属性ID
     * 关联课程属性表(driving_course_attribute)，标识该标签关联的课程属性
     */
    private Long attributeId;
}
