package com.mashang.starmate.domain.param.manager.update;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

@Data
public class DrivingInstructorUpdate {

  @Schema(description = "教练ID")
  private Long instructorId;
  @Schema(description = "用户ID",hidden = true)
  private Long userId;
  @Schema(description = "教练名字")
  private String instructorName;
  @Schema(description = "教练电话")
  private String phone;
  @Schema(description = "教练身份证ID")
  private String idNumber;
  @Schema(description = "入职时间",hidden = true)
  private Date entryDate;
  @Schema(description = "教学年限")
  private String teachingYears;
  @Schema(description = "擅长科目")
  private String goodSubject;
  @Schema(description = "教练照片")
  private String photo;
  @Schema(description = "工作状态 0在职1辞职")
  private String status;




}
