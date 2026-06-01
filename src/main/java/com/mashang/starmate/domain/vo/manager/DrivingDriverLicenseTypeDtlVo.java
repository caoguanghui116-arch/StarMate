package com.mashang.starmate.domain.vo.manager;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;


/**
 * 驾驶证类型详情VO
 * <p>
 * 用于管理端驾驶证类型管理页面展示单个驾驶证类型的详细信息，
 * 包括类型代码、名称、培训周期、学习难度等。
 * 对应接口：管理端-驾驶证类型管理-类型详情查询。
 * </p>
 *
 * @author StarMate
 */
@Data
@ApiModel(description = "驾驶证类型信息")
public class DrivingDriverLicenseTypeDtlVo {

    /** 驾驶证类型ID */
    @ApiModelProperty(value = "驾驶证类型ID")
    private Long driverLicenseId;

    /** 驾驶证类型代码（如C1、C2、B1等） */
    @ApiModelProperty(value = "驾驶代码")
    private String driverLicenseCode;

    /** 驾驶证类型名称 */
    @ApiModelProperty(value = "驾驶证类型名称")
    private String driverLicenseName;

    /** 该类型驾驶证的培训周期 */
    @ApiModelProperty(value = "培训周期")
    private String trainingCycle;

    /** 学习难度等级 */
    @ApiModelProperty(value = "学习难度")
    private String learningDifficulty;

    /** 备注信息 */
    @ApiModelProperty(value = "备注")
    private String remark;

    /** 状态（启用/停用） */
    @ApiModelProperty(value = "状态")
    private String status;


}