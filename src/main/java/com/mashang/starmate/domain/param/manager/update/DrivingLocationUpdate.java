package com.mashang.starmate.domain.param.manager.update;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 地点管理实体类
 */
@Data
@Schema(description = "地点管理实体")
public class DrivingLocationUpdate {

    @Schema(description = "地点id", example = "1")
    private Long LocationId;
    @Schema(description = "地点名称", example = "主训练场A", required = true)
    private String locationName;

    @Schema(description = "地区ID", example = "110000")
    private Long areaId;

    @Schema(description = "地点类型ID", example = "1")
    private String locationTypeId;

    @Schema(description = "地点编号", example = "LOC001")
    private String locationNo;

    @Schema(description = "容量", example = "50人")
    private String capacity;

    @Schema(description = "状态", example = "0")
    private String status;


    @Schema(description = "负责人", example = "张主任")
    private String master;

    @Schema(description = "联系电话", example = "13800138000")
    private String phoneNum;

    @Schema(description = "备注", example = "主要训练场地")
    private String remark;

    @Schema(description = "详细地址", example = "建国路88号")
    private String address;
}
