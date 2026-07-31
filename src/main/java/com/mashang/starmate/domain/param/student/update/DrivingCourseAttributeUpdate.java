package com.mashang.starmate.domain.param.student.update;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class DrivingCourseAttributeUpdate {

    @TableId(type = IdType.AUTO)
    private Long attributeId;
    private String attributeName;
    private String Introduction;
    private String type;
    @Schema(description = "课程标签")
    private String attributeLabel;
}
