package com.mashang.starmate.domain.param.manager.delete;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * 教练时间段删除参数DTO
 * 用于：管理端 - 删除教练时间段接口
 * 根据开始时间和结束时间定位并删除教练的时间段安排
 *
 * @author StarMate
 */
@Data
public class DrivingCoachTimeScheduleDelete {

    /**
     * 开始时间
     * 必填。要删除的时间段的开始时间
     * @JsonFormat：JSON序列化格式为"yyyy-MM-dd HH:mm:ss"，时区GMT+8（北京时间）
     * 校验：@NotNull — 不能为空
     */
    @NotNull(message = "开始时间不能为空")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @ApiModelProperty(value = "开始时间", required = true)
    private LocalDateTime startTime;

    /**
     * 结束时间
     * 必填。要删除的时间段的结束时间
     * @JsonFormat：JSON序列化格式为"yyyy-MM-dd HH:mm:ss"，时区GMT+8（北京时间）
     * 校验：@NotNull — 不能为空
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @NotNull(message = "开始时间不能为空")
    @ApiModelProperty(value = "结束时间", required = true)
    private LocalDateTime endTime;
}
