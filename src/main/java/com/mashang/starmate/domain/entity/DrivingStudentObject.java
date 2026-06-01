package com.mashang.starmate.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

/**
 * 学员科目关联实体类
 * 映射数据库表：driving_student_object（学员科目关联表）
 * 用于记录学员与培训科目的关联关系
 * 表示学员当前正在学习或已完成的科目
 *
 * @author StarMate
 */
@Data
public class DrivingStudentObject {

    /**
     * 学员ID（主键）
     * MyBatis Plus注解：@TableId(type = IdType.AUTO) — 主键自增策略
     * 关联学员表(driving_student)，标识学员
     */
    @TableId(type = IdType.AUTO)
    private Long studentId;

    /**
     * 科目ID
     * 关联科目表(driving_subject)，标识学员关联的培训科目
     * 如：科目一(理论)、科目二(场地)、科目三(路考)、科目四(安全文明)
     */
    private Long subjectId;

    /**
     * 删除标志
     * 取值范围：0=正常（未删除）, 2=已删除
     * 默认值：0
     */
    private String delFlag;
}
