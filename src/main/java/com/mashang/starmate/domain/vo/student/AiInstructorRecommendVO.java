package com.mashang.starmate.domain.vo.student;

import lombok.Data;

/**
 * AI教练推荐VO
 * <p>
 * 用于学员端AI智能推荐功能，返回AI分析后推荐的教练信息，
 * 包括推荐的时间段、教练评分和擅长科目。
 * 对应接口：学员端-AI推荐-获取推荐教练列表。
 * </p>
 *
 * @author StarMate
 */
@Data
public class AiInstructorRecommendVO {

    /** 推荐教练的ID */
    private Long instructorId;

    /** 推荐教练的姓名 */
    private String instructorName;

    /** AI推荐的日期，格式yyyy-MM-dd */
    private String date;

    /** AI推荐的时间段，如09:00-11:00 */
    private String timeSlot;

    /** 教练的综合评分 */
    private Double score;

    /** 教练擅长的教学科目 */
    private String goodSubject;
}
