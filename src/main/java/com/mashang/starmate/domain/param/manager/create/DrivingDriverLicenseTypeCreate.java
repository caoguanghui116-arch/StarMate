package com.mashang.starmate.domain.param.manager.create;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 驾照类型创建参数DTO
 * 用于：管理端 - 创建驾照类型接口
 * 管理员添加新的驾照类型（如C1、C2、B2、A1等）
 *
 * @author StarMate
 */
@Data
@ApiModel(description = "驾驶证类型信息")
public class DrivingDriverLicenseTypeCreate {

    /**
     * 驾照代码
     * 必填。驾照类型的代码标识
     * 如："C1"（小型汽车手动挡）、"C2"（小型汽车自动挡）、
     *    "B2"（大型货车）、"A1"（大型客车）
     */
    @ApiModelProperty(value = "驾驶代码")
    private String driverLicenseCode;

    /**
     * 驾照类型名称
     * 必填。驾照类型的完整名称
     * 如："小型汽车C1"、"小型自动挡汽车C2"
     */
    @ApiModelProperty(value = "驾驶证类型名称")
    private String driverLicenseName;

    /**
     * 培训周期
     * 该驾照类型的预计培训周期，如"3个月"、"6个月"
     */
    @ApiModelProperty(value = "培训周期")
    private String trainingCycle;

    /**
     * 学习难度
     * 数字代表星级难度，如1=一星（简单）、5=五星（困难）
     */
    @ApiModelProperty(value = "学习难度")
    private String learningDifficulty;

    /**
     * 备注
     * 驾照类型的补充说明信息
     */
    @ApiModelProperty(value = "备注")
    private String remark;

    /**
     * 状态
     * 默认值：0（正常可用）
     * 取值范围：0=正常（可用）, 1=停用（不可选）
     */
    @ApiModelProperty(value = "状态")
    private String status;
}
