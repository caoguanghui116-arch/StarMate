package com.mashang.starmate.domain.param.manager.query;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "管理管预约分页查询参数")
public class ManagerAppointmentQuery {

    @Schema(description = "预约状态")
    private String status;

    @Schema(description = "学员姓名")
    private String studentName;

    @Schema(description = "学员手机号码")
    private String phone;

    @Schema(description = "教练姓名")
    private String instructorName;

    @Schema(description = "科目名称")
    private String subjectName;

}
