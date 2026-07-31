package com.mashang.starmate.domain.vo.student;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

@Data
@Schema(description = "添加预约响应参数")
public class StudentAppointmentVo {

    @Schema(description = "教练id")
    private Long instructorId;

    @Schema(description = "教练名称")
    private String instructorName;

    @Schema(description = "教学经验")
    private String teachingYears;

    @Schema(description = "擅长科目")
    private String goodSubject;

    @Schema(description = "教练头像")
    private String photo;

    @Schema(description = "车辆id")
    private Long carId;

    @Schema(description = "车名")
    private String carName;

    @Schema(description = "颜色")
    private String carColor;

    @Schema(description = "车辆品牌")
    private String carBrand;

    @Schema(description = "车牌号")
    private String plateNumber;

    @Schema(description = "车辆状态(0 可用,1 维修中,2 保养中,3 报废)")
    private String status;

    @Schema(description = "科目id")
    private Long subjectId;

    @Schema(description = "科目姓名")
    private String subjectName;

    @Schema(description = "预约开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm",timezone = "GMT+8")
    private Date startTime;

    @Schema(description = "预约结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm",timezone = "GMT+8")
    private Date endTime;

}
