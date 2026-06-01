package com.mashang.starmate.service.manager;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.DrivingBillRecord;
import com.mashang.starmate.domain.vo.student.BillRecordDtlVo;
import com.mashang.starmate.domain.vo.student.BillRecordListVo;

/**
 * 账单记录服务接口（学员端）
 *
 * <p>业务领域：学员账单与收入统计</p>
 * <p>主要职责：</p>
 * <ul>
 *   <li>查询月度收入统计数据</li>
 *   <li>查询学员个人账单列表与详情</li>
 * </ul>
 *
 * @author StarMate
 */
public interface IBillRecordService extends IService<DrivingBillRecord> {

    /**
     * 查询上个月的总收入
     *
     * @return 上个月的总收入金额（单位：元）
     */
    double getLastMonthTotalIncome();

    /**
     * 查询当月的总收入
     *
     * @return 当月的总收入金额（单位：元）
     */
    double selectOnMonthTotalIncome();

    /**
     * 查询当前登录学员的账单汇总列表
     * <p>包含总支付金额、支付笔数和支付明细列表</p>
     *
     * @return 账单汇总信息
     */
    BillRecordListVo billRecordListVo();

    /**
     * 查询单笔支付的详细信息
     *
     * @param payId 支付记录ID
     * @return 支付详情，包含支付项目、金额、时间等信息
     */
    BillRecordDtlVo paymentDtl(Long payId);
}
