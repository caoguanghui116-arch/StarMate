package com.mashang.starmate.domain.param.manager.update;

import com.mashang.starmate.domain.entity.DrivingInstructorStudent;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

@Data
public class DrivingStudentManagerUpdate {
    @Schema(description = "学员ID",required = true, example = "1")
    private Long studentId;

    @Schema(description = "学员姓名",example = "张三")
    private String studentName;

    @Schema(description = "驾照类型ID", example = "1")
    private Long driverLicenseId;

    @Schema(description = "手机号码",  example = "13800138000")
    private String phone;

    @Schema(description = "紧急联系人电话", example = "13900139000")
    private String emergencyPhone;

    @Schema(description = "学员状态",  example = "0(再学)")
    private String status;

    @Schema(description = "身份证号",  example = "110101199001011234")
    private String idNumber;

    @Schema(description = "身份证正面照片URL", example = "/upload/id/front/xxx.jpg")
    private String idNumberFront;

    @Schema(description = "身份证背面照片URL", example = "/upload/id/back/xxx.jpg")
    private String idNumberBack;

    @Schema(description = "修改时间", example = "2024-01-15 10:30:00", hidden = true)
    private Date updateTime;

    @Schema(description = "教练学员表")
    private DrivingInstructorStudent drivingInstructorStudent;
}
