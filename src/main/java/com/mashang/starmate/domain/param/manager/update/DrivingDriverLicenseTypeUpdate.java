package com.mashang.starmate.domain.param.manager.update;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;


@Data
@Schema(description = "驾驶证类型信息")
public class DrivingDriverLicenseTypeUpdate {

    @Schema(description = "驾驶证类型ID")
    private Long driverLicenseId;

    @Schema(description = "驾驶代码")
    private String driverLicenseCode;

    @Schema(description = "驾驶证类型名称")
    private String driverLicenseName;

    @Schema(description = "培训周期")
    private String trainingCycle;

    @Schema(description = "学习难度")
    private String learningDifficulty;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "状态")
    private String status;


}
