package com.mashang.starmate.domain.vo.student;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

@Data
@Schema(description = "AI 低峰时段返回")
public class TimeSlotVO {
    /**
     * 前端展示用：09:00-11:00
     */
    @Schema(description = "可预约时间段")
    private String timeSlot;

    /**
     * 实际开始时间（Date，用于数据库计算）
     */
    @Schema(description = "实际开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm", timezone = "GMT+8")
    private Date startTime;

    /**
     * 实际结束时间
     */
    @Schema(description = "实际结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm", timezone = "GMT+8")
    private Date endTime;
}
