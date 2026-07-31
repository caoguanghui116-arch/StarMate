package com.mashang.starmate.domain.vo.manager;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

/**
 * 教练车辆列表VO
 * <p>
 * 用于管理端车辆管理页面展示车辆列表数据，包含车辆详细信息，
 * 如车辆品牌、车牌号、年检日期、载人数等完整信息。
 * 对应接口：管理端-车辆管理-车辆列表查询。
 * </p>
 *
 * @author StarMate
 */
@Data
public class DrivingCarListVo {

  /** 车辆ID（主键自增） */
  @TableId(type = IdType.AUTO)
  @Schema(description = "车辆ID",hidden = true)
  private Long carId;

  /** 所属教练ID */
  @Schema(description = "教练ID",hidden = true)
  private Long instructorId;

  /** 车辆名称 */
  @Schema(description = "车辆名字",required = true)
  private String carName;

  /** 车辆颜色 */
  @Schema(description = "车辆颜色")
  private String carColor;

  /** 车辆品牌 */
  @Schema(description = "车辆品牌")
  private String carBrand;

  /** 车辆购买日期 */
  @Schema(description = "购买日期")
  private Date buyDate;

  /** 变速箱类型（手动/自动） */
  @Schema(description = "变速箱")
  private String transmissionType;

  /** 发动机编号 */
  @Schema(description = "发动机号")
  private String ein;

  /** 车辆识别码VIN */
  @Schema(description = "vin码")
  private String vin;

  /** 年检到期日期 */
  @Schema(description = "年检到期")
  private Date motExpires;

  /** 车辆最大载人数 */
  @Schema(description = "车辆可载人数")
  private Long fullPersion;

  /** 车牌号码 */
  @Schema(description = "车牌号",required = true)
  private String plateNumber;

  /** 车辆状态（可用、维修中、保养中、报废） */
  @Schema(description = "车辆状态")
  private String status;

  /** 删除标志（0-未删除 2-已删除） */
  @Schema(description = "删除标志")
  private String delFlag;

  /** 车辆类型 */
  @Schema(description = "车辆类型")
  private String carType;


}
