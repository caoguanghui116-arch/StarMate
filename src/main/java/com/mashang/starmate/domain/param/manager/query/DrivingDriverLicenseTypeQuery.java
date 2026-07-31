package com.mashang.starmate.domain.param.manager.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;


@Data
public class DrivingDriverLicenseTypeQuery {

//    @Schema(description = "驾驶代码")
//    private String driverLicenseCode;
//
//    @Schema(description = "驾驶证类型名称")
//    private String driverLicenseName;

    @Schema(description = "驾驶证代码或类型名称")
    private String driverLicenseCodeOrName;

    @Schema(description = "状态(0存在,1删除)")
    private String status;

    @Schema(description = "学习难度(数字代表星级如1既是一星难度)")
    private String learningDifficulty;


}
