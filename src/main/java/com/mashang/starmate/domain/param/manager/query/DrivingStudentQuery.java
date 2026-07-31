package com.mashang.starmate.domain.param.manager.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 驾校学员实体类
 */
@Data
@Schema(description = "查询学员信息")
public class DrivingStudentQuery {
    @Schema(description = "学生姓名、身份证号或手机号")
    private String keyword;
    @Schema(description = "状态")
    private String status;
    @Schema(description = "科目ID")
    private String subjectId;

}
