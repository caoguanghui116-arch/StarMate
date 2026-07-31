package com.mashang.starmate.domain.vo.student;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

/**
 * 账单记录详情VO
 * <p>
 * 用于学员端账单详情页面展示单笔缴费记录的详细信息，
 * 包含缴费项目、金额、支付方式、订单号和支付状态。
 * 对应接口：学员端-我的账单-账单详情查询。
 * </p>
 *
 * @author StarMate
 */
@Data
public class BillRecordDtlVo {

    /** 缴费项目名称 */
    @Schema(description = "缴费项目名称")
    private String chargeLtemName;

    /** 缴费金额（单位：元） */
    @Schema(description = "缴费金额")
    private double amount;

    /** 支付方式（0=微信，1=支付宝，2=银行卡） */
    @Schema(description = "支付方式(0 微信,1 支付宝,2 银行卡)")
    private String payType;

    /** 支付订单ID */
    @Schema(description = "订单号")
    private Long payId;

    /** 支付业务编号（交易流水号） */
    @Schema(description = "订单号")
    private String payNo;

    /** 缴费时间 */
    @Schema(description = "缴费时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm",timezone = "GMT+8")
    private Date createTime;

    /** 支付状态（0=支付成功，1=未支付） */
    @Schema(description = "支付状态(0 支付成功 1 未支付)")
    private String status;

    /** 缴费记录的详细说明或备注 */
    @Schema(description = "详细说明")
    private String detailedExplanation;
}
