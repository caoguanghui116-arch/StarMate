package com.mashang.starmate.domain.param.student.create;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class DrivingCourseAttributeCreate {

    private String attributeName;
    private String Introduction;
    private String type;
    @Schema(description = "课程标签")
    private String attributeLabel;
}
