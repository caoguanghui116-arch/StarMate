package com.mashang.starmate.domain.param.manager.query;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 车辆查询参数DTO
 * 用于：管理端 - 车辆分页查询接口
 * 支持按车辆名称、车牌号、车辆型号、状态等条件筛选
 * Jackson注解：@JsonInclude(JsonInclude.Include.NON_NULL) — 序列化时忽略null值字段
 *
 * @author StarMate
 */
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DrivingCarQuery {

    /**
     * 车辆名称
     * 可选。按车辆名称模糊查询
     */
    @ApiModelProperty(value = "车辆名字")
    private String carName;

    /**
     * 车牌号
     * 可选。按车牌号精确或模糊查询
     */
    @ApiModelProperty(value = "车牌号")
    private String plateNumber;

    /**
     * 车辆型号/类型
     * 可选。按车辆类型筛选，如"C1教练车"、"C2教练车"
     */
    @ApiModelProperty(value = "车辆型号")
    private String carType;

    /**
     * 车辆状态
     * 可选。按车辆状态筛选
     * 取值范围：0=正常（可用）, 1=维修中, 2=报废, 3=停用
     */
    @ApiModelProperty(value = "车辆状态")
    private String status;
}
