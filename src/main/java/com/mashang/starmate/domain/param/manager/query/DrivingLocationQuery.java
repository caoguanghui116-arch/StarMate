package com.mashang.starmate.domain.param.manager.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 地点管理实体类
 */
@Data
@Schema(description = "地点管理实体")
public class DrivingLocationQuery {

//    @Schema(description = "地点名称", example = "主训练场A")
//    private String locationName;

    @Schema(description = "状态", example = "0")
    private String status;

//    @Schema(description = "负责人", example = "张主任")
//    private String master;
//
//    @Schema(description = "详细地址", example = "建国路88号")
//    private String address;

    @Schema(description = "地点类型ID", example = "1")
    private String locationTypeId;

    @Schema(description = "地点名称，详细地址，负责人", example = "主训练场A")
    private String addressOrMasterOrLocationName;
}
