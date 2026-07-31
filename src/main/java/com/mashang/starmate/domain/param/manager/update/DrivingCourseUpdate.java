package com.mashang.starmate.domain.param.manager.update;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 驾驶课程修改
 */
@Data
@Schema(description = "驾驶课程修改对象")
public class DrivingCourseUpdate {

    @Schema(description = "课程ID", example = "1")
    private Integer courseId;

    @Schema(description = "课程名称", example = "科目一理论课程")
    private String courseName;

    @Schema(description = "课程类型（0=理论课程，1=实践课程）", example = "0")
    private String type;

    @Schema(description = "总课时", example = "10")
    private String allHours;


    @Schema(description = "状态", example = "0")
    private String status;

}
