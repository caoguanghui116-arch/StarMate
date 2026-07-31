package com.mashang.starmate.domain.vo.student;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

@Data
public class PayDtlVo {

    @Schema(description = "缴费项目id")
    private Long chargeLtemId;

    @Schema(description = "缴费项目名称")
    private String chargeLtemName;

    @Schema(description = "缴费金额")
    private double amount;

    @Schema(description = "支付方式(0 微信,1 支付宝,2 银行卡)")
    private String payType;

    @Schema(description = "订单号")
    private Long payId;

    @Schema(description = "订单号")
    private String payNo;

    @Schema(description = "缴费时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm",timezone = "GMT+8")
    private Date createTime;

    @Schema(description = "支付状态(0 支付成功 1 未支付)")
    private String status;

//    @Schema(description = "详细说明")
//    private String detailedExplanation;
}
