package com.mashang.starmate.domain.vo.student;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

/**
 * 账单记录列表VO
 * <p>
 * 用于学员端"我的账单"页面展示学员的缴费汇总和缴费明细列表。
 * 包含总缴费金额、缴费次数以及每笔缴费的详细信息。
 * 对应接口：学员端-我的账单-账单列表查询。
 * </p>
 *
 * @author StarMate
 */
@Data
public class BillRecordListVo {

    /** 学员的总缴费金额（单位：元） */
    @Schema(description = "总缴费金额")
    private double totalPaymentAmount;

    /** 学员的历史缴费总次数 */
    @Schema(description = "缴费次数")
    private int paymentCount;

    /** 每笔缴费的详细信息列表 */
    @Schema(description = "缴费详情集合")
    private List<PayDtlVo> payDtlVoList;


}
