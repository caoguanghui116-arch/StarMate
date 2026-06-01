package com.mashang.starmate.domain.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 教练学员关联实体类
 * 映射数据库表：driving_instructor_student（教练学员关联表）
 * 用于管理教练与学员的师生关系
 * 记录学员被分配给哪个教练，以及学习哪个科目
 *
 * @author StarMate
 */
@Data
public class DrivingInstructorStudent {

    /**
     * 教练ID
     * 关联教练表(driving_instructor)，标识被分配的教练
     */
    @ApiModelProperty(value = "教练ID")
    private Long instructorId;

    /**
     * 学员ID
     * 关联学员表(driving_student)，标识被分配的学员
     * Swagger：hidden = true — 接口文档中隐藏
     */
    @ApiModelProperty(hidden = true)
    private Long studentId;

    /**
     * 删除标志
     * 取值范围：0=正常（未删除）, 2=已删除
     * 默认值：0
     * Swagger：hidden = true — 接口文档中隐藏
     */
    @ApiModelProperty(hidden = true)
    private String delFlag;

    /**
     * 科目ID
     * 关联科目表(driving_subject)，标识学员跟随该教练学习的科目
     * 如：科目一(理论)、科目二(场地)、科目三(路考)、科目四(安全文明)
     */
    @ApiModelProperty(value = "科目ID")
    private Long subjectId;
}
