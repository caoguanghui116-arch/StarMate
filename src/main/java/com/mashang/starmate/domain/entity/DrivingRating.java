package com.mashang.starmate.domain.entity;

import lombok.Data;

/**
 * 驾校评分实体类
 * 映射数据库表：driving_rating（教练评分表）
 * 用于记录学员对教练的评分和评价内容
 *
 * @author StarMate
 */
@Data
public class DrivingRating {

    /**
     * 评分ID（主键）
     * 评分记录的唯一标识
     */
    private Long ratingId;

    /**
     * 教练ID
     * 关联教练表(driving_instructor)，标识被评分的教练
     */
    private Long instructorId;

    /**
     * 学员ID
     * 关联学员表(driving_student)，标识发起评分的学员
     */
    private Long studentId;

    /**
     * 评价内容
     * 学员对教练的文字评价内容
     */
    private String contanct;

    /**
     * 评分
     * 学员对教练的评分，范围0.0~5.0
     * 通常精确到小数点后一位
     */
    private Double score;
}
