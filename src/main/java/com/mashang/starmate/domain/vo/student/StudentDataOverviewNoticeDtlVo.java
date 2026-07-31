package com.mashang.starmate.domain.vo.student;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

@Data
@Schema(description = "首页--数据概览响应参数(最新通知)")
public class StudentDataOverviewNoticeDtlVo {

    @Schema(description = "通知类型id")
    private Long typeId;

    @Schema(description = "通知类型名称")
    private String typeName;

    @Schema(description = "通知id")
    private Long noticeId;

    @Schema(description = "通知内容")
    private String text;

    @Schema(description = "通知时间")
    private Date publishTime;

    @Schema(description = "通知logo")
    private String titlePhoto;

//    @Schema(description = "学生ID")
//    private Long studentId;

    @Schema
    private Long userId;
}
