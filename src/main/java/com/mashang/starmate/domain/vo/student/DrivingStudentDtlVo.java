package com.mashang.starmate.domain.vo.student;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

/**
 * 驾校学员实体类
 */
@Data
@Schema(description = "驾校学员信息")
public class DrivingStudentDtlVo {

    @Schema(description = "学员ID", example = "1")
    private Long studentId;

    @Schema(description = "学员姓名", example = "张三")
    private String studentName;

    @Schema(description = "驾照类型编码", example = "C1")
    private String driverLicenseCode;

    @Schema(description = "手机号码",  example = "13800138000")
    private String phone;

    @Schema(description = "学员编号", example = "13800138000")
    private String studentCode;

    @Schema(description = "头像",  example = "13800138000")
    private String avatar;

    @Schema(description = "身份证号", example = "110101199001011234")
    private String idNumber;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @Schema(description = "创建时间", example = "2024-01-15 10:30:00")
    private Date createTime;

    @Schema(description = "邮箱")
    private String email;
}
