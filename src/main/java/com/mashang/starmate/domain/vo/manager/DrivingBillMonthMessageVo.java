package com.mashang.starmate.domain.vo.manager;

import com.alibaba.excel.annotation.ExcelProperty;
import com.mashang.starmate.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 财务月度统计数据VO
 * <p>
 * 用于管理端财务管理页面展示月度财务统计指标数据，包括收入、支出、净利润、
 * 学员缴费占比、平均客单价等核心财务指标及环比增长率。
 * 也可通过Excel注解导出为财务报表。
 * 对应接口：管理端-财务管理-月度统计数据。
 * </p>
 *
 * @author StarMate
 */
@Data
@ApiModel(value = "DrivingBillMonthMessageVo", description = "财务月度统计数据返回对象")
public class DrivingBillMonthMessageVo {

    /** 当月总收入金额（单位：元） */
    @Excel(name = "总收入金额")
    @ExcelProperty("总收入金额")
    @ApiModelProperty(value = "总收入金额", example = "286420")
    private String totalIncome;

    /** 总收入较上月的环比增长率（带正负号） */
    @Excel(name = "总收入较上月增长率")
    @ExcelProperty("总收入较上月增长率")
    @ApiModelProperty(value = "总收入较上月增长率", example = "+15%")
    private String incomeGrowth;

    /** 当月总支出金额（单位：元） */
    @Excel(name = "总支出金额")
    @ExcelProperty("总支出金额")
    @ApiModelProperty(value = "总支出金额", example = "124680")
    private String totalExpense;

    /** 总支出较上月的环比增长率（带正负号） */
    @Excel(name = "总支出较上月增长率")
    @ExcelProperty("总支出较上月增长率")
    @ApiModelProperty(value = "总支出较上月增长率", example = "-8%")
    private String expenseGrowth;

    /** 当月净利润金额 = 总收入 - 总支出 */
    @Excel(name = "净利润金额")
    @ExcelProperty("净利润金额")
    @ApiModelProperty(value = "净利润金额", example = "161740")
    private String netProfit;

    /** 净利润较上月的环比增长率（带正负号） */
    @Excel(name = "净利润较上月增长率")
    @ExcelProperty("净利润较上月增长率")
    @ApiModelProperty(value = "净利润较上月增长率", example = "+23%")
    private String profitGrowth;

    /** 当月学员缴费总收入金额 */
    @Excel(name = "学员缴费金额")
    @ExcelProperty("学员缴费金额")
    @ApiModelProperty(value = "学员缴费金额", example = "245800")
    private String studentPayment;

    /** 学员缴费占总收入的比例 */
    @Excel(name = "学员缴费占比")
    @ExcelProperty("学员缴费占比")
    @ApiModelProperty(value = "学员缴费占比", example = "86%")
    private String paymentRatio;

    /** 当月其他收入金额（非学员缴费收入） */
    @Excel(name = "其他收入金额")
    @ExcelProperty("其他收入金额")
    @ApiModelProperty(value = "其他收入金额", example = "40620")
    private String otherIncome;

    /** 其他收入占总收入的比例 */
    @Excel(name = "其他收入占比")
    @ExcelProperty("其他收入占比")
    @ApiModelProperty(value = "其他收入占比", example = "14%")
    private String otherIncomeRatio;

    /** 当月平均客单价（每位学员的平均消费金额） */
    @Excel(name = "平均客单价")
    @ExcelProperty("平均客单价")
    @ApiModelProperty(value = "平均客单价", example = "3580")
    private String avgCustomerPrice;

    /** 平均客单价较上月的环比增长率（带正负号） */
    @Excel(name = "平均客单价较上月增长率")
    @ExcelProperty("平均客单价较上月增长率")
    @ApiModelProperty(value = "平均客单价较上月增长率", example = "+5%")
    private String priceGrowth;
}
