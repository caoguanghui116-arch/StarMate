package com.mashang.starmate.domain.vo.student;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
@Schema(description = "首页--学员端数据概览响应参数")
public class StudentDataOverviewDtlVo {

    @Schema(description = "学员id")
    private Long studentId;

    @Schema(description = "学员名称")
    private String studentName;

    @Schema(description = "学员当前学习科目id")
    private Long subjectId;

    @Schema(description = "学员当前学习科目名称")
    private String subjectName;

    @Schema(description = "学员头像")
    private String avatar;

    @Schema(description = "最新通知")
    private List<StudentDataOverviewNoticeDtlVo> DataOverviewNoticeDtlVoS;
}
