package com.mashang.starmate.domain.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 驾照类型实体类
 * 映射数据库表：driving_driver_license_type（驾照类型表）
 * 用于管理驾校提供的各类驾照类型信息
 * 如：C1(小型汽车手动挡)、C2(小型汽车自动挡)、B2(大型货车)、A1(大型客车)等
 *
 * @author StarMate
 */
@Data
@ApiModel(description = "驾驶证类型信息")
public class DrivingDriverLicenseType {

    /**
     * 驾照类型ID（主键）
     * MyBatis Plus注解：@TableId(type = IdType.AUTO) — 主键自增策略
     */
    @TableId(type = IdType.AUTO)
    @ApiModelProperty(value = "驾驶证类型ID")
    private Long driverLicenseId;

    /**
     * 驾照代码
     * 必填。驾照类型的代码标识，如"C1"、"C2"、"B2"、"A1"等
     */
    @ApiModelProperty(value = "驾驶代码")
    private String driverLicenseCode;

    /**
     * 驾照类型名称
     * 必填。驾照类型的显示名称，如"小型汽车C1"、"小型自动挡汽车C2"等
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
     * 创建时间
     * MyBatis Plus注解：@TableField(fill = FieldFill.INSERT) — 插入时自动填充当前时间
     */
    @TableField(fill = FieldFill.INSERT)
    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    /**
     * 更新时间
     * MyBatis Plus注解：@TableField(fill = FieldFill.INSERT_UPDATE)
     *   — 插入和更新时自动填充当前时间
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    @ApiModelProperty(value = "更新时间")
    private Date updateTime;

    /**
     * 学习难度
     * 该驾照类型的学习难度等级
     * 取值范围：简单、中等、困难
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
     * 取值范围：0=正常（可用）, 1=停用（不可选）
     * 默认值：0
     */
    @ApiModelProperty(value = "状态")
    private String status;

    /**
     * 删除标志
     * 取值范围：0=正常（未删除）, 2=已删除
     * 默认值：0
     */
    @ApiModelProperty(value = "删除标志")
    private Integer delFlag;
}
