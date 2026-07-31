package com.mashang.starmate.domain.vo.manager;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

/**
 * 支付记录VO
 * <p>
 * 用于管理端财务管理页面展示支付记录列表数据，包含支付编号、
 * 收费项目、金额、支付类型、状态等支付相关信息。
 * 对应接口：管理端-财务管理-支付记录列表查询。
 * </p>
 *
 * @author StarMate
 */
@Data
public class DrivingPayRecordVo {
    /** 支付记录唯一标识ID */
    @Schema(description = "支付ID")
    private Long payId;

    /** 支付业务编号（支付宝/微信交易流水号） */
    @Schema(description = "支付编号")
    private String payNo;

    /** 发起支付的用户ID */
    @Schema(description = "用户ID")
    private Long userId;

    /** 关联的车辆ID */
    @Schema(description = "车辆ID")
    private Long carId;

    /** 关联的车辆名称 */
    @Schema(description = "车辆名称")
    private String carName;

    /** 车辆车牌号 */
    @Schema(description = "车牌号")
    private String plateNumber;

    /** 收费项目ID */
    @Schema(description = "收费项目ID")
    private Long chargeLtemId;

    /** 收费项目名称 */
    @Schema(description = "收费项目名称")
    private String chargeLtemName;

    /** 支付金额（单位：元） */
    @Schema(description = "金额")
    private double amount;

    /** 支付记录详细说明或备注 */
    @Schema(description = "详细说明")
    private String detailedExplanation;

    /** 支付类型（全额/分期等） */
    @Schema(description = "支付类型")
    private String payType;

    /** 支付状态（待支付/已支付/已退款） */
    @Schema(description = "状态")
    private String status;

    /** 支付记录创建时间 */
    @Schema(description = "创建时间")
    private Date createTime;

    /** 逻辑删除标志 */
    @Schema(description = "删除标志")
    private String delFlag;

}
