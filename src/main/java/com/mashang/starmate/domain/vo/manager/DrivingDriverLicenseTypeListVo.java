package com.mashang.starmate.domain.vo.manager;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 驾驶证类型列表VO
 * <p>
 * 用于管理端驾驶证类型管理页面展示驾驶证类型列表数据，
 * 每个条目包含驾驶证类型的基本信息及创建时间。
 * 对应接口：管理端-驾驶证类型管理-类型列表查询。
 * </p>
 *
 * @author StarMate
 */
@Data
@ApiModel(value = "驾照类型列表VO", description = "驾照类型列表VO")
public class DrivingDriverLicenseTypeListVo {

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

    /** 创建时间，格式化北京时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    /** 学习难度等级 */
    @ApiModelProperty(value = "学习难度")
    private String learningDifficulty;

    /** 状态代码 */
    @ApiModelProperty(value = "状态")
    private String status;

    /** 状态中文名称 */
    @ApiModelProperty(value = "状态名称")
    private String statusName;


}
