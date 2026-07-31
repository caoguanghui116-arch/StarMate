package com.mashang.starmate.domain.vo.manager;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * 管理端首页数据概览VO
 * <p>
 * 用于管理端/教练端首页展示核心业务数据概览，包括学员总数、
 * 在学人数、本月收入、待处理预约等关键指标，并提供环比数据
 * （上月数据、昨日数据）用于趋势对比。同时包含最新通知列表。
 * 对应接口：管理端-首页-数据概览。
 * </p>
 *
 * @author StarMate
 */
@Data
@Schema(description = "首页--教练端数据概览响应参数")
public class ManagerDataOverviewDtlVo {

    /** 系统总学员数 */
    @Schema(description = "总学员数")
    private int studentNumber;

    /** 状态为"在学"的学员数量 */
    @Schema(description = "在学学员")
    private int learnStudent;

    /** 本月总收入金额 */
    @Schema(description = "本月收入")
    private Double totalRevenue;

    /** 本月待处理的预约申请数 */
    @Schema(description = "待处理预约")
    private int pendingAppointments;

    /** 上个月总学员数（用于环比计算） */
    @Schema(description = "上个月总学员数")
    private int lastMonthStudentNumber;

    /** 上个月在学学员数（用于环比计算） */
    @Schema(description = "上个月在学学员")
    private int lastMonthLearnStudent;

    /** 上个月总收入金额（用于环比计算） */
    @Schema(description = "上个月总收入")
    private Double lastMonthTotalRevenue;

    /** 昨日待处理预约数（用于日环比对比） */
    @Schema(description = "昨日待处理预约")
    private int lastDayPendingAppointments;

    /** 最新系统通知列表 */
    @Schema(description = "最新通知")
    private List<DataOverviewNoticeDtlVo> DataOverviewNoticeDtlVoS;
}
