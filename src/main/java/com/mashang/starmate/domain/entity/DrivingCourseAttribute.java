package com.mashang.starmate.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

/**
 * 课程属性实体类
 * 映射数据库表：driving_course_attribute（课程属性表）
 * 用于管理课程的自定义属性信息，支持为不同课程配置不同的属性字段
 * 如：学员学习进度属性、考试状态属性等
 *
 * @author StarMate
 */
@Data
public class DrivingCourseAttribute {

    /**
     * 属性ID（主键）
     * MyBatis Plus注解：@TableId(type = IdType.AUTO) — 主键自增策略
     */
    @TableId(type = IdType.AUTO)
    private Long attributeId;

    /**
     * 属性名称
     * 必填。属性的显示名称，如"学习进度"、"考试状态"、"练习次数"等
     */
    private String attributeName;

    /**
     * 属性介绍
     * 属性的详细描述说明
     */
    private String Introduction;

    /**
     * 删除标志
     * 取值范围：0=正常（未删除）, 2=已删除
     * 默认值：0
     */
    private String delFlag;

    /**
     * 属性类型
     * 属性的数据类型或分类
     * 如：文本、数字、日期、下拉选择等
     */
    private String type;

    /**
     * 属性标签
     * MyBatis Plus注解：@TableField("attribute_lable") — 映射数据库字段为attribute_lable
     * 属性的简短标签名，用于界面显示
     */
    @TableField("attribute_lable")
    private String attributeLabel;
}
