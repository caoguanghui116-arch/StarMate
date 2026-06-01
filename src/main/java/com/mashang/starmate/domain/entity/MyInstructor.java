package com.mashang.starmate.domain.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 我的教练视图实体类
 * 对应数据库查询结果（非映射单表），用于学员端"我的教练"功能
 * 聚合了教练基本信息、可预约时间、评分、车辆信息等
 * 这是一个VO（视图对象），由多表关联查询产生
 *
 * @author StarMate
 */
@Data
public class MyInstructor {

    /**
     * 学员ID
     * 关联学员表(driving_student)，标识当前学员
     */
    @ApiModelProperty(value = "学员ID")
    private Long studentId;

    /**
     * 教练ID
     * 关联教练表(driving_instructor)，标识学员的教练
     */
    @ApiModelProperty(value = "教练ID")
    private Long instructorId;

    /**
     * 教练姓名
     * 教练的真实姓名
     */
    @ApiModelProperty(value = "教练名字")
    private String instructorName;

    /**
     * 教练电话
     * 教练的联系电话
     */
    @ApiModelProperty(value = "教练电话")
    private String phone;

    /**
     * 教练证号
     * 教练的从业资格证书编号
     */
    @ApiModelProperty(value = "教练证号")
    private String instructorNo;

    /**
     * 教练状态
     * 取值范围：0=正常（在职）, 1=停用（离职）, 2=休假
     */
    @ApiModelProperty(value = "教练状态")
    private String status;

    /**
     * 教学年限
     * 教练从事驾驶培训的年数
     */
    @ApiModelProperty(value = "教学年限")
    private String teachingYears;

    /**
     * 擅长科目
     * 教练擅长的培训科目
     */
    @ApiModelProperty(value = "擅长科目")
    private String goodSubject;

    /**
     * 可预约开始时间
     * 教练可接受预约的时间段开始
     */
    @ApiModelProperty(value = "可预约开始时间")
    private Date schedulabelTimeStart;

    /**
     * 可预约结束时间
     * 教练可接受预约的时间段结束
     */
    @ApiModelProperty(value = "可预约结束时间")
    private Date schedulabelTimeEnd;

    /**
     * 不可预约开始时间
     * 教练不可预约时间段开始（休息时间）
     */
    @ApiModelProperty(value = "可预约开始时间")
    private Date noTimeStart;

    /**
     * 不可预约结束时间
     * 教练不可预约时间段结束
     */
    @ApiModelProperty(value = "不可预约开始时间")
    private Date noTimeEnd;

    /**
     * 教练评分
     * 学员对教练的综合评分，范围0.0~5.0
     */
    @ApiModelProperty(value = "教练评分")
    private Double score;

    /**
     * 车辆ID
     * 教练使用的主要车辆ID
     */
    @ApiModelProperty(value = "车辆ID")
    private Long carId;

    /**
     * 车牌号
     * 教练使用的主要车辆车牌号
     */
    @ApiModelProperty(value = "车牌号")
    private String plateNumber;
}
