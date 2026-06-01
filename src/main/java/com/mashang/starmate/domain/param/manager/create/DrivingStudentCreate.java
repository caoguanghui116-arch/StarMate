package com.mashang.starmate.domain.param.manager.create;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.mashang.starmate.domain.entity.DrivingInstructorStudent;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 学员创建参数DTO
 * 用于：管理端 - 添加学员接口
 * 管理员在后台手动添加新学员信息，同时可分配教练
 *
 * @author StarMate
 */
@Data
@ApiModel(description = "添加学员")
public class DrivingStudentCreate {

    /**
     * 学员ID（主键）
     * 创建时由数据库自动生成
     * Swagger：hidden = true — 接口文档中隐藏
     */
    @TableId(type = IdType.AUTO)
    @ApiModelProperty(value = "学员ID", example = "1", hidden = true)
    private Long studentId;

    /**
     * 学员姓名
     * 必填。学员的真实姓名
     */
    @ApiModelProperty(value = "学员姓名", required = true, example = "张三")
    private String studentName;

    /**
     * 关联系统用户ID
     * 创建学员时会自动创建对应的系统用户，由系统自动填充
     * Swagger：hidden = true — 接口文档中隐藏
     */
    @ApiModelProperty(value = "关联系统用户ID", example = "1001", hidden = true)
    private Long userId;

    /**
     * 驾照类型ID
     * 必填。关联驾照类型表(driving_driver_license_type)
     * 如：1=C1(小型汽车手动挡), 2=C2(小型汽车自动挡)
     */
    @ApiModelProperty(value = "驾照类型ID", required = true, example = "1")
    private Long driverLicenseId;

    /**
     * 手机号码
     * 必填。学员的联系电话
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
     * 由系统自动设置，创建时默认为0（在学）
     * 取值范围：0=在学, 1=结业, 2=退学, 3=暂停
     * Swagger：hidden = true — 接口文档中隐藏
     */
    @ApiModelProperty(value = "学员状态", example = "0(在学)", hidden = true)
    private String status;

    /**
     * 身份证号
     * 必填。学员的身份证号码
     */
    @ApiModelProperty(value = "身份证号", required = true, example = "110101199001011234")
    private String idNumber;

    /**
     * 身份证正面照片URL
     * 学员身份证正面（人像面）的照片路径
     */
    @ApiModelProperty(value = "身份证正面照片URL", example = "/upload/id/front/xxx.jpg")
    private String idNumberFront;

    /**
     * 身份证背面照片URL
     * 学员身份证背面（国徽面）的照片路径
     */
    @ApiModelProperty(value = "身份证背面照片URL", example = "/upload/id/back/xxx.jpg")
    private String idNumberBack;

    /**
     * 删除标志
     * 由系统自动设置，默认为0（未删除）
     * 取值范围：0=正常（未删除）, 2=已删除
     * Swagger：hidden = true — 接口文档中隐藏
     */
    @ApiModelProperty(value = "删除标志(0-未删除 2-已删除)", example = "0", hidden = true)
    private String delFlag;

    /**
     * 创建时间
     * 由系统自动填充当前时间
     * Swagger：hidden = true — 接口文档中隐藏
     */
    @ApiModelProperty(value = "创建时间", example = "2024-01-15 10:30:00", hidden = true)
    private Date createTime;

    /**
     * 教练学员关联信息
     * 可选。创建学员时同时分配教练
     * 包含教练ID、科目ID等关联信息
     */
    @ApiModelProperty(value = "教练学员表")
    private DrivingInstructorStudent drivingInstructorStudent;
}
