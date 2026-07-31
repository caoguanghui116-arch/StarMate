package com.mashang.starmate.domain.vo.student;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class MyInstructorVo {
    @Schema(description = "学员ID")
    private Long studentId;
    @Schema(description = "教练ID")
    private Long instructorId;
    @Schema(description = "教练名字")
    private String instructorName;
    @Schema(description = "教练电话")
    private String phone;
    @Schema(description = "教练证号")
    private String instructorNo;
    @Schema(description = "教练状态")
    private String status;
    @Schema(description = "教学年限")
    private String teachingYears;
    @Schema(description = "擅长科目")
    private String goodSubject;
//    @Schema(description = "可预约开始时间")
//    private Date schedulabelTimeStart;
//    @Schema(description = "可预约结束时间")
//    private Date schedulabelTimeEnd;
//    @Schema(description = "可预约开始时间")
//    private Date noTimeStart;
//    @Schema(description = "不可预约开始时间")
//    private Date noTimeEnd;
    @Schema(description = "教练评分")
    private Double score;
    @Schema(description = "车辆ID")
    private Long carId;
    @Schema(description = "车牌号")
    private String plateNumber;
    @Schema(description = "学员数")
    private Long studentNum;
}
