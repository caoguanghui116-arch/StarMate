package com.mashang.starmate.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 教练车辆关联实体类
 * 映射数据库表：driving_instructor_car（教练车辆关联表）
 * 用于管理教练与车辆的分配/关联关系
 * 一个教练可以使用多辆车，一辆车也可以分配给多个教练
 *
 * @author StarMate
 */
@Data
public class DrivingInstructorCar {

    /**
     * 车辆ID（主键）
     * MyBatis Plus注解：@TableId(type = IdType.AUTO) — 主键自增策略
     * 关联车辆表(driving_car)
     * Swagger：hidden = true — 接口文档中隐藏
     */
    @TableId(type = IdType.AUTO)
    @ApiModelProperty(value = "车辆ID", hidden = true)
    private Long carId;

    /**
     * 教练ID
     * 关联教练表(driving_instructor)，标识车辆分配的教练
     * Swagger：hidden = true — 接口文档中隐藏
     */
    @ApiModelProperty(value = "教练ID", hidden = true)
    private Long instructorId;

    /**
     * 车辆名称
     * 必填。车辆的显示名称
     */
    @ApiModelProperty(value = "车辆名字", required = true)
    private String carName;

    /**
     * 购买日期
     * 车辆的购入日期
     */
    @ApiModelProperty(value = "购买日期")
    private Date buyDate;

    /**
     * 车牌号
     * 必填。车辆的注册牌照号码
     */
    @ApiModelProperty(value = "车牌号", required = true)
    private String plateNumber;

    /**
     * 车辆类型
     * 如：小型汽车(C1/C2)、大型货车(B2)等
     */
    @ApiModelProperty(value = "车辆类型")
    private String carType;

    /**
     * 车辆状态
     * 取值范围：0=正常（可用）, 1=维修中, 2=报废, 3=停用
     * 默认值：0
     * Swagger：hidden = true — 接口文档中隐藏
     */
    @ApiModelProperty(value = "车辆状态", hidden = true)
    private String status;

    /**
     * 删除标志
     * 取值范围：0=正常（未删除）, 2=已删除
     * 默认值：0
     * Swagger：hidden = true — 接口文档中隐藏
     */
    @ApiModelProperty(value = "删除标志", hidden = true)
    private String delFlag;
}
