package com.mashang.starmate.domain.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 驾校教练实体类
 * 映射数据库表：driving_instructor（教练信息表）
 * 用于管理驾校教练的个人信息、教学资质、可预约时间等
 *
 * @author StarMate
 */
@Data
public class DrivingInstructor {

    /**
     * 教练ID（主键）
     * MyBatis Plus注解：@TableId(type = IdType.AUTO) — 主键自增策略
     */
    @TableId(type = IdType.AUTO)
    @ApiModelProperty(value = "教练ID")
    private Long instructorId;

    /**
     * 用户ID
     * 关联系统用户表(sys_user)，教练对应的登录账号
     */
    @ApiModelProperty(value = "用户ID")
    private Long userId;

    /**
     * 教练姓名
     * 必填。教练的真实姓名
     */
    @ApiModelProperty(value = "教练名字")
    private String instructorName;

    /**
     * 教练联系电话
     * 必填。教练的手机号码，用于学员联系
     */
    @ApiModelProperty(value = "教练电话")
    private String phone;

    /**
     * 教练身份证号码
     * 必填。教练的身份证号，用于身份验证
     */
    @ApiModelProperty(value = "教练身份证ID")
    private String idNumber;

    /**
     * 入职日期
     * 教练加入驾校的日期
     */
    @ApiModelProperty(value = "入职时间")
    private Date entryDate;

    /**
     * 教练证号
     * 必填。教练员的从业资格证书编号
     */
    @ApiModelProperty(value = "教练证号")
    private String instructorNo;

    /**
     * 教练状态
     * 取值范围：0=正常（在职）, 1=停用（离职）, 2=休假
     * 默认值：0
     */
    @ApiModelProperty(value = "教练状态")
    private String status;

    /**
     * 教学年限
     * 教练从事驾驶培训的年数，如"5年"
     */
    @ApiModelProperty(value = "教学年限")
    private String teachingYears;

    /**
     * 擅长科目
     * 教练擅长的培训科目，如"科目二(场地),科目三(路考)"
     */
    @ApiModelProperty(value = "擅长科目")
    private String goodSubject;

    /**
     * 可预约开始时间
     * 教练每日可接受预约的开始时间
     */
    @ApiModelProperty(value = "可预约开始时间")
    private Date schedulabelTimeStart;

    /**
     * 可预约结束时间
     * 教练每日可接受预约的结束时间
     */
    @ApiModelProperty(value = "可预约结束时间")
    private Date schedulabelTimeEnd;

    /**
     * 不可预约开始时间
     * 教练不可预约时段的开始时间（如休息时间）
     */
    @ApiModelProperty(value = "可预约开始时间")
    private Date noTimeStart;

    /**
     * 不可预约结束时间
     * 教练不可预约时段的结束时间
     */
    @ApiModelProperty(value = "不可预约开始时间")
    private Date noTimeEnd;

    /**
     * 教练照片
     * 教练头像或证件照的URL路径
     */
    @ApiModelProperty(value = "教练照片")
    private String photo;

    /**
     * 教练证件
     * 教练资格证书照片的URL路径
     */
    @ApiModelProperty(value = "教练证件")
    private String certificate;

    /**
     * 删除标志
     * 取值范围：0=正常（未删除）, 2=已删除
     * 默认值：0
     */
    @ApiModelProperty(value = "删除标志")
    private String delFlag;

    /**
     * 教练评分
     * 学员对教练的综合评分，范围0.0~5.0
     * 由学员评价后系统自动计算平均值
     */
    @ApiModelProperty(value = "教练评分")
    private Double score;

    /**
     * 评价内容
     * 学员对教练的总体评价摘要
     */
    @ApiModelProperty(value = "评价内容")
    private String content;

    /**
     * 学员评价详情
     * MyBatis Plus注解：@TableField(exist = false) — 非数据库字段，仅用于数据传输
     * 关联 DrivingRating 实体，用于返回学员对教练的评价信息
     */
    @TableField(exist = false)
    @ApiModelProperty(value = "学员评价")
    private DrivingRating rating;

    /**
     * 车辆信息
     * MyBatis Plus注解：@TableField(exist = false) — 非数据库字段，仅用于数据传输
     * 关联 DrivingCar 实体，用于返回教练使用的车辆详情
     */
    @TableField(exist = false)
    @ApiModelProperty(value = "车辆信息")
    private DrivingCar drivingCar;

    /**
     * 驾照类型ID
     * 关联驾照类型表(driving_driver_license_type)
     * 标识教练可以教学的驾照类型（如C1、C2等）
     */
    @ApiModelProperty(value = "驾驶代码ID")
    private String driverLicenseId;
}
