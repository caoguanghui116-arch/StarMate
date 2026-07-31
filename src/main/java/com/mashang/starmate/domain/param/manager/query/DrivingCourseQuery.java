package com.mashang.starmate.domain.param.manager.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class DrivingCourseQuery {
    @Schema(description = "课程状态", example = "0")
    private String status;
    @Schema(description = "课程类型（0=理论课程，1=实践课程）", example = "0")
    private String type;
    @Schema(description = "课程名称", example = "科目一理论课程")
    private String courseName;
}
