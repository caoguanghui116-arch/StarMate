package com.mashang.starmate.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 驾校车辆实体类
 * 映射数据库表：driving_car（驾校车辆表）
 * 用于管理驾校所有教练车的基本信息和状态
 *
 * @author StarMate
 */
@Data
public class DrivingCar {

    /**
     * 车辆ID（主键）
     * MyBatis Plus注解：@TableId(type = IdType.AUTO) — 主键自增策略
     * Swagger注解：hidden = true — 接口文档中隐藏此字段
     */
    @TableId(type = IdType.AUTO)
    @ApiModelProperty(value = "车辆ID", hidden = true)
    private Long carId;

    /**
     * 教练ID
     * 关联教练表(driving_instructor)，标识该车辆所属的教练
     * Swagger注解：hidden = true — 接口文档中隐藏此字段
     */
    @ApiModelProperty(value = "教练ID", hidden = true)
    private Long instructorId;

    /**
     * 车辆名称
     * 必填。车辆的显示名称，如"教练车A001"
     */
    @ApiModelProperty(value = "车辆名字", required = true)
    private String carName;

    /**
     * 车辆颜色
     * 如：白色、黑色、银色、蓝色等
     */
    @ApiModelProperty(value = "车辆颜色")
    private String carColor;

    /**
     * 车辆品牌
     * 如：大众、丰田、本田、比亚迪等
     */
    @ApiModelProperty(value = "车辆品牌")
    private String carBrand;

    /**
     * 购买日期
     * 车辆的购入日期
     */
    @ApiModelProperty(value = "购买日期")
    private Date buyDate;

    /**
     * 变速箱类型
     * 取值范围：手动挡、自动挡
     * 用于区分C1(手动挡)和C2(自动挡)教练车
     */
    @ApiModelProperty(value = "变速箱")
    private String transmissionType;

    /**
     * 发动机号(EIN)
     * 车辆发动机的唯一标识编号
     */
    @ApiModelProperty(value = "发动机号")
    private String ein;

    /**
     * VIN码（车辆识别码）
     * 车辆的唯一识别码，由17位字符组成
     */
    @ApiModelProperty(value = "vin码")
    private String vin;

    /**
     * 年检到期日期
     * 车辆下次年检的截止日期，到期后车辆不可用于教学
     */
    @ApiModelProperty(value = "年检到期")
    private Date motExpires;

    /**
     * 车辆可载人数
     * 车辆最大核载人数（含司机）
     */
    @ApiModelProperty(value = "车辆可载人数")
    private Long fullPersion;

    /**
     * 车牌号
     * 必填。车辆的注册牌照号码
     */
    @ApiModelProperty(value = "车牌号", required = true)
    private String plateNumber;

    /**
     * 车辆状态
     * 取值范围：0=正常（可用）, 1=维修中, 2=报废, 3=停用
     * 默认值：0
     */
    @ApiModelProperty(value = "车辆状态")
    private String status;

    /**
     * 删除标志
     * 取值范围：0=正常（未删除）, 2=已删除
     * 默认值：0
     */
    @ApiModelProperty(value = "删除标志")
    private String delFlag;

    /**
     * 车辆类型
     * 如：小型汽车(C1/C2)、大型货车(B2)、中型客车(B1)等
     */
    @ApiModelProperty(value = "车辆类型")
    private String carType;
}
