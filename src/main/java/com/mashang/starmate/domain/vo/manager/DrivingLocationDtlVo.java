package com.mashang.starmate.domain.vo.manager;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 培训地点详情VO
 * <p>
 * 用于管理端地点管理页面展示单个培训地点的详细信息，
 * 包括地点基本信息、所属地区、类型、容量、负责人等完整信息。
 * 对应接口：管理端-地点管理-地点详情查询。
 * </p>
 *
 * @author StarMate
 */
@Data
@ApiModel(description = "地点管理实体")
public class DrivingLocationDtlVo {

    /** 地点ID */
    @ApiModelProperty(value = "地点id", example = "1")
    private Long LocationId;

    /** 地点名称 */
    @ApiModelProperty(value = "地点名称", example = "主训练场A", required = true)
    private String locationName;

    /** 所属地区ID，关联地区表 */
    @ApiModelProperty(value = "地区ID", example = "110000", notes = "关联地区表")
    private Long areaId;

    /** 所属地区名称 */
    private String areaName;

    /** 地点类型ID，关联字典表 */
    @ApiModelProperty(value = "地点类型ID", example = "1", notes = "关联字典表")
    private String locationTypeId;

    /** 地点类型名称（字典转换后的中文名称） */
    @ApiModelProperty(value = "地点类型名称",example = "体育场")
    private String locationTypeName;

    /** 地点编号 */
    @ApiModelProperty(value = "地点编号", example = "LOC001")
    private String locationNo;

    /** 地点容量（如：50人） */
    @ApiModelProperty(value = "容量", example = "50人")
    private String capacity;

    /** 地点状态代码（0:正常 1:停用） */
    @ApiModelProperty(value = "状态", example = "0", notes = "0:正常 1:停用")
    private String status;

    /** 地点状态中文名称 */
    @ApiModelProperty(value = "状态名称", example = "正常")
    private String statusName;

    /** 逻辑删除标志（0:正常 1:删除） */
    @ApiModelProperty(value = "删除标志", example = "0", notes = "0:正常 1:删除")
    private String delFlag;

    /** 地点负责人姓名 */
    @ApiModelProperty(value = "负责人", example = "张主任")
    private String master;

    /** 地点联系电话 */
    @ApiModelProperty(value = "联系电话", example = "13800138000")
    private String phoneNum;

    /** 备注信息 */
    @ApiModelProperty(value = "备注", example = "主要训练场地")
    private String remark;

    /** 详细地址 */
    @ApiModelProperty(value = "详细地址", example = "建国路88号")
    private String address;
}