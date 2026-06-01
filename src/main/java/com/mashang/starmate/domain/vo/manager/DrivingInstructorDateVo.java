package com.mashang.starmate.domain.vo.manager;


import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 教练可预约时间VO
 * <p>
 * 用于管理端展示教练的可预约时间段和不可预约时间段信息。
 * 管理员可据此设置和查看教练的时间安排。
 * 对应接口：管理端-教练管理-教练时间安排查询。
 * </p>
 *
 * @author StarMate
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@Data
public class DrivingInstructorDateVo {

  /** 教练ID */
  @ApiModelProperty(value = "教练ID")
  private Long instructorId;

  /** 教练姓名 */
  @ApiModelProperty(value = "教练名字")
  private String instructorName;

  /** 教练当前状态（在职、休假等） */
  @ApiModelProperty(value = "教练状态")
  private String status;

  /** 可预约时间段的开始时间 */
  @ApiModelProperty(value = "可预约开始时间")
  private Date schedulabelTimeStart;

  /** 可预约时间段的结束时间 */
  @ApiModelProperty(value = "可预约结束时间")
  private Date schedulabelTimeEnd;

  /** 不可预约时间段的开始时间 */
  @ApiModelProperty(value = "可预约开始时间")
  private Date noTimeStart;

  /** 不可预约时间段的结束时间 */
  @ApiModelProperty(value = "不可预约开始时间")
  private Date noTimeEnd;

}
