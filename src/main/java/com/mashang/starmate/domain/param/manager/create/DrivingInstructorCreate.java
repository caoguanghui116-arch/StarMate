package com.mashang.starmate.domain.param.manager.create;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 教练创建参数DTO
 * 用于：管理端 - 创建教练接口
 * 管理员添加新的教练信息，包括基本信息、准教车型等
 *
 * @author StarMate
 */
@Data
public class DrivingInstructorCreate {

    /**
     * 教练ID（主键）
     * 创建时由数据库自动生成，不需要前端传递
     * Swagger：hidden = true — 接口文档中隐藏
     */
    @TableId(type = IdType.AUTO)
    @ApiModelProperty(value = "教练ID", hidden = true)
    private Long instructorId;

    /**
     * 用户ID
     * 创建教练时会自动创建对应的系统用户，不需要前端传递
     * Swagger：hidden = true — 接口文档中隐藏
     */
    @ApiModelProperty(value = "用户ID", hidden = true)
    private Long userId;

    /**
     * 教练姓名
     * 必填。教练的真实姓名
     */
    @ApiModelProperty(value = "教练名字", required = true)
    private String instructorName;

    /**
     * 教练联系电话
     * 必填。教练的手机号码
     */
    @ApiModelProperty(value = "教练电话", required = true)
    private String phone;

    /**
     * 教练身份证号码
     * 必填。教练的身份证号，用于身份验证
     */
    @ApiModelProperty(value = "教练身份证ID", required = true)
    private String idNumber;

    /**
     * 入职日期
     * 教练加入驾校的日期
     * Swagger：hidden = true — 接口文档中隐藏
     */
    @ApiModelProperty(value = "入职时间", hidden = true)
    private Date entryDate;

    /**
     * 教学年限
     * 教练从事驾驶培训的年数，如"5年"
     */
    @ApiModelProperty(value = "教学年限")
    private String teachingYears;

    /**
     * 擅长科目
     * 必填。教练擅长的培训科目
     * 如"科目二(场地),科目三(路考)"
     */
    @ApiModelProperty(value = "擅长科目", required = true)
    private String goodSubject;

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
     * 准教车型
     * 必填。教练可以教学的驾照类型ID，多个用逗号分隔
     * 示例："1,2" 表示可以教C1和C2
     * 关联驾照类型表(driving_driver_license_type)
     */
    @ApiModelProperty(value = "准教车型", example = "1,2")
    private String driverLicenseIds;
}
