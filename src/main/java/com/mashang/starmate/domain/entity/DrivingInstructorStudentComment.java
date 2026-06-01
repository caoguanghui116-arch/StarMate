package com.mashang.starmate.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 教练学员评论实体类
 * 映射数据库表：driving_instructor_student_comment（学员评论表）
 * 用于记录学员对教练的教学评价和评分
 * 学员完成培训后可以对教练进行打分和文字评价
 *
 * @author StarMate
 */
@Data
public class DrivingInstructorStudentComment {

    /**
     * 评论ID（主键）
     * MyBatis Plus注解：@TableId(type = IdType.AUTO) — 主键自增策略
     */
    @TableId(type = IdType.AUTO)
    @ApiModelProperty(value = "评论ID")
    private Long commentId;

    /**
     * 学员ID
     * 关联学员表(driving_student)，标识发起评论的学员
     */
    @ApiModelProperty(value = "学员ID")
    private Long studentId;

    /**
     * 教练ID
     * 关联教练表(driving_instructor)，标识被评论的教练
     */
    @ApiModelProperty(value = "教练ID")
    private Long instructorId;

    /**
     * 评价内容
     * 学员对教练的文字评价，可包含教学内容、服务态度等方面
     */
    @ApiModelProperty(value = "评论内容")
    private String evaluationContent;

    /**
     * 评分
     * 学员对教练的评分，范围0.0~5.0
     */
    @ApiModelProperty(value = "评分")
    private Double score;

    /**
     * 评论时间
     * 学员提交评价的日期时间
     */
    @ApiModelProperty(value = "评论时间")
    private Date commentDate;
}
