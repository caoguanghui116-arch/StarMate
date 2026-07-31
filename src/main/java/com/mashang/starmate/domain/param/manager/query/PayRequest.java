package com.mashang.starmate.domain.param.manager.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class PayRequest {


    // 固定项目时必传
    @Schema(description = "项目id(固定项目时必传)")
    private Long chargeItemId;

    // 自定义项目时必传
    @Schema(description = "项目名称(自定义项目时必传)")
    private String chargeItemName;
    @Schema(description = "金额(自定义项目时必传)")
    private Double amount;

    // 通用
    //缴费详细说明
    @Schema(description = "缴费详细说明(通用)")
    private String detailedExplanation;
}
