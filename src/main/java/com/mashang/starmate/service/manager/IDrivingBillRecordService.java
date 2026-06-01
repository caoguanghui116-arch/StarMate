package com.mashang.starmate.service.manager;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.DrivingBillRecord;
import com.mashang.starmate.domain.param.manager.query.DrivingBillRecordQuery;
import com.mashang.starmate.domain.vo.manager.DrivingBillMonthMessageVo;
import com.mashang.starmate.domain.vo.manager.DrivingBillRecordListVo;
import com.mashang.starmate.domain.vo.manager.DrivingBillYearMessageVo;
import com.mashang.starmate.domain.vo.manager.DrivingGroupMonthVo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 财务账单记录服务接口（管理端）
 *
 * <p>业务领域：驾校财务管理与统计分析</p>
 * <p>主要职责：</p>
 * <ul>
 *   <li>财务账单的分页查询与条件筛选（按学员、角色、支付方式等）</li>
 *   <li>年度财务汇总报表（总收入、总支出、净利润、利润率等）</li>
 *   <li>月度财务汇总报表（含环比增长分析）</li>
 *   <li>年度收入趋势统计（按月分组）</li>
 *   <li>年度财务多维度数据查询（收入、支出、学员数等）</li>
 * </ul>
 *
 * @author StarMate
 */
public interface IDrivingBillRecordService extends IService<DrivingBillRecord> {

    /**
     * 分页查询所有财务账单信息
     * <p>支持按学员姓名、角色类型、支付方式、时间范围等条件筛选</p>
     * <p>教练的账单金额前面加"-"号，学员的加"+"号以区分收支</p>
     *
     * @param page  分页参数
     * @param query 查询条件（用户名、角色ID、支付方式、时间范围等）
     * @return 财务账单列表分页结果
     */
    Page<DrivingBillRecordListVo> queryBillRecord(@Param("page") Page<DrivingBillRecordListVo> page,
                                                  @Param("query") DrivingBillRecordQuery query);

    /**
     * 年度财务汇总
     * <p>计算指定年份的总收入、总支出、净利润、利润率、学员总数、同比变化率等指标</p>
     *
     * @param year 年份字符串（如 "2026年" 或 "2026"）
     * @return 年度财务汇总信息
     */
    DrivingBillYearMessageVo queryAll(String year);

    /**
     * 年度财务多维度数据
     * <p>返回指定年份的收支、学员数等多维度数据列表</p>
     *
     * @param year 年份字符串
     * @return 年度财务数据列表
     */
    List<DrivingBillYearMessageVo> DrivingBillYearMessageVo(String year);

    /**
     * 月度财务汇总
     * <p>计算指定月份的总收入、总支出、净利润、客单价、各项环比增长率等</p>
     *
     * @param yearAndMonth 年月字符串（如 "2026年6月"）
     * @return 月度财务汇总信息
     */
    DrivingBillMonthMessageVo queryMonthAll(String yearAndMonth);

    /**
     * 查询指定年份的月度收入趋势
     * <p>按月份分组统计收入，自动补全无数据的月份（设值为0）</p>
     *
     * @param year 年份字符串
     * @return 12个月份的收入趋势数据
     */
    List<DrivingGroupMonthVo> queryIncomeTrendByYear(String year);

    /**
     * 查询用户的角色ID
     *
     * @param userId 用户ID
     * @return 角色ID
     */
    Long selectRoleId(Long userId);

    /**
     * 新增账单记录
     * <p>根据支付ID生成对应的账单记录</p>
     *
     * @param payId 支付记录ID
     * @return 影响行数
     */
    int saveDrivingBillRecord(Long payId);
}
