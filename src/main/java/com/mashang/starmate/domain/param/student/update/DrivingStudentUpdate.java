package com.mashang.starmate.domain.param.student.update;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 驾校学员实体类
 */
@Data
@Schema(description = "驾校学员信息")
public class DrivingStudentUpdate {

    @Schema(description = "学员ID", example = "1")
    private Long studentId;

    @Schema(description = "学员姓名", example = "张三")
    private String studentName;

    @Schema(description = "手机号码",  example = "13800138000")
    private String phone;

    @Schema(description = "头像",  example = "13800138000")
    private String avatar;


}
