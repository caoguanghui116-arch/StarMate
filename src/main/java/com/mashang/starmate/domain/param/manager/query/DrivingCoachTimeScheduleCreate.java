package com.mashang.starmate.domain.param.manager.query;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * 教练时间段查询/创建参数DTO
 * 用于：管理端 - 根据时间段查询教练可用时间接口
 * 注意：虽然类名带"Create"但位于query包中，实际用于查询条件传递
 *
 * @author StarMate
 */
@Data
public class DrivingCoachTimeScheduleCreate {

    /**
     * 开始时间
     * 必填。查询时间段的起始时间
     * @JsonFormat：JSON序列化格式为"yyyy-MM-dd HH:mm:ss"，时区GMT+8（北京时间）
     * 校验：@NotNull — 不能为空
     */
    @NotNull(message = "开始时间不能为空")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @ApiModelProperty(value = "开始时间", required = true)
    private LocalDateTime startTime;

    /**
     * 结束时间
     * 必填。查询时间段的截止时间
     * @JsonFormat：JSON序列化格式为"yyyy-MM-dd HH:mm:ss"，时区GMT+8（北京时间）
     * 校验：@NotNull — 不能为空
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @NotNull(message = "开始时间不能为空")
    @ApiModelProperty(value = "结束时间", required = true)
    private LocalDateTime endTime;
}
