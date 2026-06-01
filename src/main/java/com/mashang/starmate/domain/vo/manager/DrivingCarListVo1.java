package com.mashang.starmate.domain.vo.manager;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 教练车辆简要列表VO
 * <p>
 * 用于管理端车辆管理中展示车辆的简要信息列表（比DrivingCarListVo更精简）。
 * 适合在教练详情等页面中作为子列表展示。
 * 对应接口：管理端-车辆管理-教练关联车辆列表。
 * </p>
 *
 * @author StarMate
 */
@Data
public class DrivingCarListVo1 {

  /** 车辆ID */
  private Long carId;

  /** 车辆名称 */
  @ApiModelProperty(value = "车辆名字")
  private String carName;

  /** 车辆品牌 */
  @ApiModelProperty(value = "车辆品牌")
  private String carBrand;

  /** 车辆购买日期 */
  @ApiModelProperty(value = "购买日期")
  private Date buyDate;

  /** 年检到期日期 */
  @ApiModelProperty(value = "年检到期")
  private Date motExpires;

  /** 车辆最大载人数 */
  @ApiModelProperty(value = "车辆可载人数")
  private Long fullPersion;

  /** 车牌号码 */
  @ApiModelProperty(value = "车牌号")
  private String plateNumber;

  /** 车辆状态（可用、维修中、保养中、报废） */
  @ApiModelProperty(value = "车辆状态")
  private String status;

  /** 车辆类型 */
  @ApiModelProperty(value = "车辆类型")
  private String carType;


}
