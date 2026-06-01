package com.mashang.starmate.domain.vo.manager;


import com.mashang.starmate.domain.entity.DrivingCar;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 单个教练详情VO
 * <p>
 * 用于管理端教练管理页面展示单个教练的完整详细信息，包括个人资质、
 * 车辆信息、学员评价统计（总评价数和综合评分）等。
 * 对应接口：管理端-教练管理-教练详情查询。
 * </p>
 *
 * @author StarMate
 */
@Data
public class DrivingOneInstructorVo {

  /** 教练ID */
  @ApiModelProperty(value = "教练ID")
  private Long instructorId;

  /** 教练姓名 */
  @ApiModelProperty(value = "教练名字")
  private String instructorName;

  /** 教练联系电话 */
  @ApiModelProperty(value = "教练电话")
  private String phone;

  /** 教练身份证号码 */
  @ApiModelProperty(value = "教练身份证ID")
  private String idNumber;

  /** 入职时间 */
  @ApiModelProperty(value = "入职时间")
  private Date entryDate;

  /** 教练资格证书编号 */
  @ApiModelProperty(value = "教练证号")
  private String instructorNo;

  /** 教练当前状态（在职/休假/离职） */
  @ApiModelProperty(value = "教练状态")
  private String status;

  /** 从事驾驶教学的年数 */
  @ApiModelProperty(value = "教学年限")
  private String teachingYears;

  /** 教练擅长的教学科目 */
  @ApiModelProperty(value = "擅长科目")
  private String goodSubject;

  /** 教练照片URL */
  @ApiModelProperty(value = "教练照片")
  private String photo;

  /** 教练资格证书照片URL */
  @ApiModelProperty(value = "教练证件")
  private String certificate;

  /** 逻辑删除标志（0-未删除 2-已删除） */
  @ApiModelProperty(value = "删除标志")
  private String delFlag;

  /** 教练关联的车辆信息 */
  @ApiModelProperty(value = "车辆信息")
  private DrivingCar drivingCar;

  /** 教练当前负责的学员总数 */
  @ApiModelProperty(value = "学生数量")
  private Long studentNum;

  /** 该教练收到的评价总数 */
  @ApiModelProperty(value = "总评价数")
  private Long ratingNum;

  /** 教练综合评分（所有评价的平均分） */
  @ApiModelProperty(value = "综合评分")
  private Double overAllRating;

  /** 准教驾驶证类型代码 */
  @ApiModelProperty(value = "驾驶代码")
  private String driverLicenseCode;

  /** 准教驾驶证类型名称 */
  @ApiModelProperty(value = "驾驶证类型名称")
  private String driverLicenseName;



}
