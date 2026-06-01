package com.mashang.starmate.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 驾校场地实体类
 * 映射数据库表：driving_location（训练场地表）
 * 用于管理驾校的训练场地信息，包括场地名称、地址、容量、负责人等
 *
 * @author StarMate
 */
@Data
@ApiModel(description = "地点管理实体")
public class DrivingLocation {

    /**
     * 场地ID（主键）
     * MyBatis Plus注解：@TableId(type = IdType.AUTO) — 主键自增策略
     */
    @TableId(type = IdType.AUTO)
    @ApiModelProperty(value = "地点ID", example = "1")
    private Long locationId;

    /**
     * 场地名称
     * 必填。训练场地的名称，如"主训练场A"、"科目二考场"
     */
    @ApiModelProperty(value = "地点名称", example = "主训练场A", required = true)
    private String locationName;

    /**
     * 场地类型ID
     * 关联系统字典表，标识场地类型
     * 如：科目二训练场、科目三训练场、综合训练场等
     */
    @ApiModelProperty(value = "地点类型ID", example = "1", notes = "关联字典表")
    private String locationTypeId;

    /**
     * 场地编号
     * 场地的唯一编号，如"LOC001"
     */
    @ApiModelProperty(value = "地点编号", example = "LOC001")
    private String locationNo;

    /**
     * 容量
     * 该场地同时可容纳的学员人数，如"50人"
     */
    @ApiModelProperty(value = "容量", example = "50人")
    private String capacity;

    /**
     * 场地状态
     * 取值范围：0=正常（可用）, 1=停用（不可用）
     * 默认值：0
     */
    @ApiModelProperty(value = "状态", example = "0", notes = "0:正常 1:停用")
    private String status;

    /**
     * 删除标志
     * 取值范围：0=正常（未删除）, 2=已删除
     * 默认值：0
     */
    @ApiModelProperty(value = "删除标志", example = "0", notes = "0:正常 1:删除")
    private String delFlag;

    /**
     * 负责人
     * 该场地的管理人员姓名
     */
    @ApiModelProperty(value = "负责人", example = "张主任")
    private String master;

    /**
     * 地区ID
     * 关联地区表(area)，标识场地所在行政区划
     */
    @ApiModelProperty(value = "地区ID", example = "110000", notes = "关联地区表")
    private Long areaId;

    /**
     * 联系电话
     * 场地管理方的联系电话
     */
    @ApiModelProperty(value = "联系电话", example = "13800138000")
    private Long phoneNum;

    /**
     * 备注
     * 场地的补充说明信息
     */
    @ApiModelProperty(value = "备注", example = "主要训练场地")
    private String remark;

    /**
     * 详细地址
     * 场地的详细街道地址，如"建国路88号"
     */
    @ApiModelProperty(value = "详细地址", example = "建国路88号")
    private String address;
}
