package com.mashang.starmate.domain.vo.student;

import lombok.Data;

import java.util.Date;

/**
 * AI推荐时间段VO
 * <p>
 * 用于学员端AI推荐功能中返回建议的预约时间段信息。
 * 包含时间段的文字描述和实际的起止时间。
 * 对应接口：学员端-AI推荐-智能时间段推荐。
 * </p>
 *
 * @author StarMate
 */
@Data
public class AiTimeSlotVO {
    /** 时间段的文字描述，如09:00-11:00 */
    private String timeSlot;

    /** 时间段的实际开始时间 */
    private Date startTime;

    /** 时间段的实际结束时间 */
    private Date endTime;
}
