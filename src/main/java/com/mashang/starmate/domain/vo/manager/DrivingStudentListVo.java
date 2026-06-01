package com.mashang.starmate.domain.vo.manager;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.mashang.starmate.domain.entity.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 学员列表VO
 * <p>
 * 用于管理端学员管理页面展示学员列表数据，包含学员的个人基本信息、
 * 身份证信息、驾驶证类型以及教练学员关联关系。
 * 对应接口：管理端-学员管理-学员列表查询。
 * </p>
 *
 * @author StarMate
 */
@Data
@ApiModel(description = "驾校学员信息")
public class DrivingStudentListVo  {

    /** 学员ID（主键自增） */
    @TableId(type = IdType.AUTO)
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

    /** 学员手机号码 */
    @ApiModelProperty(value = "手机号码", required = true, example = "13800138000")
    private String phone;

    /** 紧急联系人电话 */
    @ApiModelProperty(value = "紧急联系人电话", example = "13900139000")
    private String emergencyPhone;

    /** 学员状态（0=在学，1=毕业，2=休学等） */
    @ApiModelProperty(value = "学员状态",  example = "0(再学)")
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

    /** 逻辑删除标志（0-未删除 2-已删除），值为null时不序列化 */
    @ApiModelProperty(value = "删除标志(0-未删除 2-已删除)", example = "0")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String delFlag;

    /** 记录创建时间 */
    @ApiModelProperty(value = "创建时间", example = "2024-01-15 10:30:00")
    private Date createTime;

    /** 记录最后修改时间 */
    @ApiModelProperty(value = "修改时间", example = "2024-01-15 10:30:00")
    private Date updateTime;

    /** 驾驶证类型编码（隐藏字段，不对外展示） */
    @ApiModelProperty(value = "驾驶证编码",hidden = true)
    private String driverLicenseCode;

    /** 驾驶证类型名称（隐藏字段，不对外展示） */
    @ApiModelProperty(value = "驾驶证名字",hidden = true)
    private String driverLicenseName;

    /** 教练-学员关联关系信息 */
    @ApiModelProperty(value = "教练学员表")
    private DrivingInstructorStudent drivingInstructorStudent;

}