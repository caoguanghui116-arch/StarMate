package com.mashang.starmate.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

/**
 * 课程属性学习记录实体类
 * 映射数据库表：driving_course_attribute_record（课程属性学习记录表）
 * 用于记录学员对课程属性的学习情况
 * 记录某个学员是否学习（或完成）了某个课程属性相关的内容
 *
 * @author StarMate
 */
@Data
public class DrivingCourseAttributeRecord {

    /**
     * 学习记录ID（主键）
     * MyBatis Plus注解：@TableId(value = "study_id", type = IdType.AUTO)
     *   — 映射数据库主键字段为study_id
     *   — 主键自增策略
     */
    @TableId(value = "study_id", type = IdType.AUTO)
    private Long studyId;

    /**
     * 课程属性ID
     * 关联课程属性表(driving_course_attribute)，标识学习的课程属性
     */
    private Long courseAttributeId;

    /**
     * 用户ID
     * 关联系统用户表(sys_user)，标识学习该属性的学员
     */
    private Long userId;
}
