package com.mashang.starmate.domain.vo.manager;

import lombok.Data;

/**
 * 按月分组统计VO
 * <p>
 * 用于管理端财务管理页面，展示按月分组的收入统计数据。
 * 在财务报表图表（如柱状图、折线图）中作为数据源使用。
 * 对应接口：管理端-财务管理-月度收入趋势统计。
 * </p>
 *
 * @author StarMate
 */
@Data
public class DrivingGroupMonthVo {

    /** 月份，格式”yyyy-MM”，如”2025-01” */
    private String month;

    /** 当月收入金额，单位为元 */
    private String monthIncome;
}
