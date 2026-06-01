package com.mashang.starmate.service.impl.student;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 预约高峰时段统计VO
 *
 * <p>用途：封装按"星期+时间段"维度统计的预约高峰数据</p>
 * <p>数据来源：</p>
 * <ul>
 *   <li>本周真实数据：{@code AppointmentServiceImpl.getWeeklyAppointmentPeaks()}</li>
 *   <li>AI预测数据：{@code AppointmentServiceImpl.getNextWeeklyAppointmentPeaks()}</li>
 * </ul>
 * <p>该VO在服务层和AI层之间传递，也用于前端预约高峰图表展示</p>
 *
 * @author StarMate
 */
@Data
@ApiModel("本周预约高峰返回参数")
public class AppointmentPeakVO {

    /** 星期标识，如：周一、周二、周三... */
    @ApiModelProperty("周几")
    private String week;

    /** 时间段描述，格式：HH:mm-HH:mm，如：09:00-11:00 */
    @ApiModelProperty("时间段(例如09:00-11:00)")
    private String timeRange;

    /** 该时段内的预约次数 */
    @ApiModelProperty("预约次数")
    private Integer count;
}
