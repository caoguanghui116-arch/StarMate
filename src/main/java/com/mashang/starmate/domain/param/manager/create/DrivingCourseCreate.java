package com.mashang.starmate.domain.param.manager.create;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 课程创建参数DTO
 * 用于：管理端 - 创建课程接口
 * 管理员添加新的驾驶培训课程
 *
 * @author StarMate
 */
@Data
public class DrivingCourseCreate {

    /**
     * 课程名称
     * 必填。如"科目一理论基础"、"科目二场地驾驶"、"VIP速成班"等
     */
    @ApiModelProperty(value = "课程名称", required = true, example = "科目一理论基础")
    private String courseName;

    /**
     * 总学时
     * 必填。该课程包含的总培训学时数，如"40"（表示40学时）
     */
    @ApiModelProperty(value = "总学时", required = true, example = "40")
    private String allHours;

    /**
     * 课程类型
     * 必填。课程分类标识
     * 取值范围：0=理论课程, 1=实践课程
     */
    @ApiModelProperty(value = "课程类型", required = true, example = "0")
    private String type;

    /**
     * 课程状态
     * 必填。课程是否可用
     * 取值范围：0=正常（可用）, 1=停用（不可选）
     */
    @ApiModelProperty(value = "课程状态", required = true, example = "0")
    private String status;
}
