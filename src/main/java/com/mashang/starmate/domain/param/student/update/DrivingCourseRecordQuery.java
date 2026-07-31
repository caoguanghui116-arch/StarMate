package com.mashang.starmate.domain.param.student.update;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
@Data
public class DrivingCourseRecordQuery {

    @Schema(description = "内容id")
    private Long contentId;
//    @Schema(description = "记录id")
//    private Long recordId;
    @Schema(description = "观看时长")
    private String viewTime;
}
