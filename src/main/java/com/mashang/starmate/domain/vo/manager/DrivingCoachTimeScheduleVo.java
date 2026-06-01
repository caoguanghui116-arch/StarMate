package com.mashang.starmate.domain.vo.manager;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 教练时间排班VO
 * <p>
 * 用于管理端教练排班管理，展示教练的可用时间段安排。
 * 每个时间段由开始时间和结束时间定义，并标注该时间段的状态。
 * 对应接口：管理端-教练管理-时间排班查询/设置。
 * </p>
 *
 * @author StarMate
 */
@Data
public class DrivingCoachTimeScheduleVo {

    /** 教练ID */
    private String instructorId;

    /** 排班记录ID */
    private Long scheduleId;

    /** 排班开始时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime startTime;

    /** 排班结束时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime endTime;

    /** 时间段状态（可预约/已预约/不可用） */
    private String status;
}
