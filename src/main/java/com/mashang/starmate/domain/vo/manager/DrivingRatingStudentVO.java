package com.mashang.starmate.domain.vo.manager;

import lombok.Data;

import java.util.Date;

/**
 * 学员评价VO
 * <p>
 * 用于管理端查看学员对教练的评价记录，包含评价人信息、
 * 被评价教练信息、评价分数、评价内容及时间。
 * 对应接口：管理端-评价管理-学员评价列表查询。
 * </p>
 *
 * @author StarMate
 */
@Data
public class DrivingRatingStudentVO {
    /** 评价记录ID */
    private Long ratingId;

    /** 评价关联的科目ID */
    private Long subjectId;

    /** 科目名称 */
    private String subjectName;

    /** 被评价的教练ID */
    private Long instructorId;

    /** 被评价的教练姓名 */
    private String instructorName;

    /** 评价的学员ID */
    private Long studentId;

    /** 评价的学员姓名 */
    private String studentName;

    /** 学员对应的系统用户ID */
    private Long studentUserId;

    /** 评价内容/文字描述 */
    private String contanct;

    /** 评价分数 */
    private Double score;

    /** 评价创建时间 */
    private Date createTime;
}
