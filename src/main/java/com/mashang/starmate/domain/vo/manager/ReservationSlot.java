package com.mashang.starmate.domain.vo.manager;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 教练预约时间段参数VO
 * <p>
 * 用于管理端设置教练的预约时间安排，定义教练的可预约时间段
 * 和不可预约时间段。接受前端传入的时间参数。
 * 对应接口：管理端-教练管理-教练时间安排设置。
 * </p>
 *
 * @author StarMate
 */
@Data
@ApiModel("教练时间安排参数")
public class ReservationSlot {

    /** 被设置的教练ID */
    @ApiModelProperty("教练id")
    private Long instructorId;

    /** 教练可预约时间段的开始时间 */
    @ApiModelProperty("教练可预约开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm",timezone = "GMT+8")
    private Date schedulabelTimeStart;

    /** 教练可预约时间段的结束时间 */
    @ApiModelProperty("教练可预约结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm",timezone = "GMT+8")
    private Date schedulabelTimeEnd;

    /** 教练不可预约时间段的开始时间 */
    @ApiModelProperty("教练不可预约开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm",timezone = "GMT+8")
    private Date noTimeStart;

    /** 教练不可预约时间段的结束时间 */
    @ApiModelProperty("教练不可预约结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm",timezone = "GMT+8")
    private Date noTimeEnd;
}
