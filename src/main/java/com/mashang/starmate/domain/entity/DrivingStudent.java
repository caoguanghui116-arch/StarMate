package com.mashang.starmate.domain.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 驾校学员实体类
 * 映射数据库表：driving_student（学员信息表）
 * 用于管理驾校学员的个人信息、学习进度、所报驾照类型等
 *
 * @author StarMate
 */
@Data
@ApiModel(description = "驾校学员信息")
public class DrivingStudent {

    /**
     * 学员ID（主键）
     * MyBatis Plus注解：@TableId(type = IdType.AUTO) — 主键自增策略
     */
    @TableId(type = IdType.AUTO)
    @ApiModelProperty(value = "学员ID", example = "1")
    private Long studentId;

    /**
     * 学员姓名
     * 必填。学员的真实姓名
     */
    @ApiModelProperty(value = "学员姓名", example = "张三")
    private String studentName;

    /**
     * 关联系统用户ID
     * 关联系统用户表(sys_user)，学员对应的登录账号
     */
    @ApiModelProperty(value = "关联系统用户ID", example = "1001")
    private Long userId;

    /**
     * 驾照类型ID
     * 关联驾照类型表(driving_driver_license_type)
     * 标识学员报名的驾照类型，如C1(手动挡小型汽车)、C2(自动挡小型汽车)、B2(大型货车)等
     */
    @ApiModelProperty(value = "驾照类型ID", example = "1")
    private Long driverLicenseId;

    /**
     * 手机号码
     * 必填。学员的联系电话，用于接收通知和教练联系
     */
    @ApiModelProperty(value = "手机号码", required = true, example = "13800138000")
    private String phone;

    /**
     * 紧急联系人电话
     * 在紧急情况下联系的备用电话号码
     */
    @ApiModelProperty(value = "紧急联系人电话", example = "13900139000")
    private String emergencyPhone;

    /**
     * 学员状态
     * 取值范围：
     *   0=在学（正在学习培训中）
     *   1=结业（已完成培训并通过考试）
     *   2=退学（已退学）
     *   3=暂停（暂时中断学习）
     * 默认值：0
     */
    @ApiModelProperty(value = "学员状态", example = "0(在学)")
    private String status;

    /**
     * 头像
     * 学员头像照片的URL路径
     */
    @ApiModelProperty(value = "头像")
    private String avatar;

    /**
     * 身份证号
     * 必填。学员的身份证号码，用于身份验证和考试报名
     */
    @ApiModelProperty(value = "身份证号", required = true, example = "110101199001011234")
    private String idNumber;

    /**
     * 身份证正面照片URL
     * 学员身份证正面（人像面）的扫描件或照片路径
     */
    @ApiModelProperty(value = "身份证正面照片URL", example = "/upload/id/front/xxx.jpg")
    private String idNumberFront;

    /**
     * 身份证背面照片URL
     * 学员身份证背面（国徽面）的扫描件或照片路径
     */
    @ApiModelProperty(value = "身份证背面照片URL", example = "/upload/id/back/xxx.jpg")
    private String idNumberBack;

    /**
     * 删除标志
     * 取值范围：0=正常（未删除）, 2=已删除
     * 默认值：0
     */
    @ApiModelProperty(value = "删除标志(0-未删除 2-已删除)", example = "0")
    private String delFlag;

    /**
     * 创建时间
     * 学员信息录入系统的时间，由系统自动填充
     */
    @ApiModelProperty(value = "创建时间", example = "2024-01-15 10:30:00")
    private Date createTime;

    /**
     * 修改时间
     * MyBatis Plus注解：@TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
     *   — 映射数据库字段为update_time
     *   — INSERT和UPDATE时自动填充当前时间
     */
    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    @ApiModelProperty(value = "修改时间", example = "2024-01-15 10:30:00")
    private Date updateTime;

    /**
     * 驾驶证编码
     * MyBatis Plus注解：@TableField(exist = false) — 非数据库字段，仅用于数据传输
     * 关联驾照类型表的编码，如"C1"、"C2"
     * Swagger：hidden = true — 接口文档中隐藏
     */
    @ApiModelProperty(value = "驾驶证编码", hidden = true)
    @TableField(exist = false)
    private String driverLicenseCode;

    /**
     * 驾驶证名称
     * MyBatis Plus注解：@TableField(exist = false) — 非数据库字段，仅用于数据传输
     * 关联驾照类型表的名称，如"小型汽车C1"
     * Swagger：hidden = true — 接口文档中隐藏
     */
    @ApiModelProperty(value = "驾驶证名字", hidden = true)
    @TableField(exist = false)
    private String driverLicenseName;

    /**
     * 教练学员关联信息
     * MyBatis Plus注解：@TableField(exist = false) — 非数据库字段，仅用于数据传输
     * 用于返回学员与教练的关联关系详情
     */
    @TableField(exist = false)
    @ApiModelProperty(value = "教练学员表")
    private DrivingInstructorStudent drivingInstructorStudent;
}
