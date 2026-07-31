package com.mashang.starmate.domain.param.manager.update;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.Size;
import java.util.Date;

@Data
public class DrivingCarUpdate {
    @Schema(description = "车辆ID",required = true)
    private Long carId;
    @Size(min = 2, max = 50, message = "车辆名称长度2-50")
    @Schema(description = "车辆名字")
    private String carName;
    @Schema(description = "车辆颜色")
    private String carColor;
    @Schema(description = "车辆品牌")
    private String carBrand;
    @Schema(description = "变速箱")
    private String transmissionType;
    @Schema(description = "发动机号")
    private String ein;
    @Schema(description = "vin码")
    private String vin;
    @Schema(description = "年检到期")
    private Date motExpires;
    @Schema(description = "车辆可载人数")
    private Long fullPersion;
    @Schema(description = "车牌号")
    private String plateNumber;
    @Schema(description = "车辆类型")
    private String carType;
    @Schema(description = "车辆状态")
    private String status;

}
