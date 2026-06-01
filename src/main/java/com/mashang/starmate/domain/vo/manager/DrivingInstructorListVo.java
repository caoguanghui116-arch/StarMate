package com.mashang.starmate.domain.vo.manager;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.mashang.starmate.domain.entity.DrivingCar;
import com.mashang.starmate.domain.entity.DrivingRating;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 教练列表VO
 * <p>
 * 用于管理端教练管理页面展示教练列表数据，包含教练的完整个人信息、
 * 资质证书、关联车辆信息、学员评价及教学统计等。
 * 对应接口：管理端-教练管理-教练列表查询。
 * </p>
 *
 * @author StarMate
 */
@Data
public class DrivingInstructorListVo {

  /** 教练ID（主键自增） */
  @TableId(type = IdType.AUTO)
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

  /** 教练综合评分 */
  @ApiModelProperty(value = "教练评分")
  private Double score;

  /** 学员对教练的评价信息 */
  @ApiModelProperty(value = "学员评价")
  private DrivingRating drivingRating;

  /** 教练关联的车辆信息 */
  @ApiModelProperty(value = "车辆信息")
  private DrivingCar drivingCar;

  /** 教练当前负责的学员数量 */
  @ApiModelProperty(value = "学生数量")
  private Long studentNum;

  /** 准教驾驶证类型代码 */
  @ApiModelProperty(value = "驾驶代码")
  private String driverLicenseCode;

  /** 准教驾驶证类型名称 */
  @ApiModelProperty(value = "驾驶证类型名称")
  private String driverLicenseName;

  /** 准教类型ID */
  @ApiModelProperty(value = "准教类型ID")
  private String driverLicenseID;



}
