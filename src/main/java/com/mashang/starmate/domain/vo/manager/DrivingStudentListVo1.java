package com.mashang.starmate.domain.vo.manager;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 学员详细信息VO
 * <p>
 * 用于管理端学员管理页面展示单个学员的完整详细信息，包含学员信息、
 * 课程进度、教练信息、学习状态等扩展字段。
 * 相比DrivingStudentListVo包含更多学习进度相关字段。
 * 对应接口：管理端-学员管理-学员详情查询。
 * </p>
 *
 * @author StarMate
 */
@Data
@ApiModel(description = "驾校学员个体信息")
public class DrivingStudentListVo1 {

    /** 学员ID */
    @ApiModelProperty(value = "学员ID", example = "1")
    private Long studentId;

    /** 学员真实姓名 */
    @ApiModelProperty(value = "学员姓名", example = "张三")
    private String studentName;

    /** 关联的系统用户ID */
    @ApiModelProperty(value = "关联系统用户ID", example = "1001")
    private Long userId;

    /** 报考的驾照类型ID */
    @ApiModelProperty(value = "驾照类型ID", example = "1")
    private Long driverLicenseId;

    /** 驾驶证类型代码（C1/C2等） */
    @ApiModelProperty(value = "驾驶代码")
    private String driverLicenseCode;

    /** 驾驶证类型名称 */
    @ApiModelProperty(value = "驾驶证类型名称")
    private String driverLicenseName;

    /** 学员手机号码 */
    @ApiModelProperty(value = "手机号码", required = true, example = "13800138000")
    private String phone;

    /** 紧急联系人电话 */
    @ApiModelProperty(value = "紧急联系人电话", example = "13900139000")
    private String emergencyPhone;

    /** 学员状态（0=在学，1=毕业，2=休学等） */
    @ApiModelProperty(value = "学员状态",  example = "0(在学)")
    private String status;

    /** 学员身份证号 */
    @ApiModelProperty(value = "身份证号", required = true, example = "110101199001011234")
    private String idNumber;

    /** 身份证正面照片URL */
    @ApiModelProperty(value = "身份证正面照片URL", example = "/upload/id/front/xxx.jpg")
    private String idNumberFront;

    /** 身份证背面照片URL */
    @ApiModelProperty(value = "身份证背面照片URL", example = "/upload/id/back/xxx.jpg")
    private String idNumberBack;

    /** 逻辑删除标志（0-未删除 2-已删除） */
    @ApiModelProperty(value = "删除标志(0-未删除 2-已删除)", example = "0")
    private String delFlag;

    /** 记录创建时间 */
    @ApiModelProperty(value = "创建时间", example = "2024-01-15 10:30:00")
    private Date createTime;

    /** 记录最后修改时间 */
    @ApiModelProperty(value = "修改时间", example = "2024-01-15 10:30:00")
    private Date updateTime;

    /** 当前学习科目ID */
    @ApiModelProperty(value = "课目ID")
    private Long subjectId;

    /** 当前学习科目名称 */
    @ApiModelProperty(value = "课目名称")
    private String subjectName;

    /** 已完成的学时数 */
    @ApiModelProperty(value = "已完成学时")
    private String finishedHours;

    /** 学习状态（如：学习中、已完成等） */
    @ApiModelProperty(value = "学习状态")
    private String studyStatus;

    /** 分配的教练ID */
    @ApiModelProperty(value = "教练ID")
    private Long instructorId;

    /** 分配的教练姓名 */
    @ApiModelProperty(value = "教练名字")
    private String instructorName;

    /** 教练联系电话 */
    @ApiModelProperty(value = "教练电话")
    private String instructorPhone;

    /** 教练综合评分 */
    @ApiModelProperty(value = "教练评分")
    private Double score;

    /** 教练身份证号码 */
    @ApiModelProperty(value = "教练身份证ID")
    private String instructorIdNumber;
}