package com.mashang.starmate.domain.vo.student;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "所有教练信息响应参数")
public class MyAppointmentDtlVo {

    @Schema(description = "教练id")
    private Long instructorId;

    @Schema(description = "教练名称")
    private String instructorName;

    @Schema(description = "车辆id")
    private Long carId;

    @Schema(description = "车名")
    private String carName;

    @Schema(description = "车辆品牌")
    private String carBrand;

    @Schema(description = "车牌号")
    private String plateNumber;

    @Schema(description = "地点ID")
    private Long locationId;

    @Schema(description = "地点名称")
    private String locationName;

    @Schema(description = "科目id")
    private Long subjectId;

    @Schema(description = "科目名称")
    private String subjectName;

    @Schema(description = "预约处理状况(0 已确认 1 待审核 2 已完成 3 已取消)")
    private String status;

}
