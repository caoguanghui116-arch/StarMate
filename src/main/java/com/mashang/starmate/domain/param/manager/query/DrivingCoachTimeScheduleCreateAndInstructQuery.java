package com.mashang.starmate.domain.param.manager.query;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * 教练时间段与教练联合查询参数DTO
 * 用于：管理端 - 按时间段查询教练及其时间安排接口
 * 支持根据时间段范围查询教练的排班情况
 *
 * @author StarMate
 */
@Data
public class DrivingCoachTimeScheduleCreateAndInstructQuery {

    /**
     * 开始时间
     * 必填。查询时间段的起始时间
     * @DateTimeFormat：Spring MVC参数绑定时的日期格式
     * 校验：@NotNull — 不能为空
     */
    @NotNull(message = "开始时间不可为空哦哦哦")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "开始时间", required = false)
    private LocalDateTime startTime;

    /**
     * 结束时间
     * 必填。查询时间段的截止时间
     * @DateTimeFormat：Spring MVC参数绑定时的日期格式
     * 校验：@NotNull — 不能为空
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @NotNull(message = "结束时间不可为空oooq")
    @ApiModelProperty(value = "结束时间", required = false)
    private LocalDateTime endTime;
}
