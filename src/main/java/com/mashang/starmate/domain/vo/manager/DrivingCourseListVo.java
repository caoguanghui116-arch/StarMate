package com.mashang.starmate.domain.vo.manager;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 驾驶课程列表VO
 * <p>
 * 用于管理端课程管理页面展示课程列表数据，包含课程基本信息、
 * 状态、类型以及关联的学习资料列表。
 * 对应接口：管理端-课程管理-课程列表查询。
 * </p>
 *
 * @author StarMate
 */
@Data
@ApiModel(value = "DrivingCourseListVo", description = "驾驶课程列表响应对象")
public class DrivingCourseListVo {

    /** 课程ID */
    @ApiModelProperty(value = "课程ID", example = "1")
    private Long courseId;

    /** 课程名称 */
    @ApiModelProperty(value = "课程名称", example = "科目一理论课程")
    private String courseName;

    /** 课程总课时数 */
    @ApiModelProperty(value = "总课时", example = "10")
    private String allHours;

    /** 课程状态（0=进行中，1=已结束） */
    @ApiModelProperty(value = "课程状态（0=进行中，1=已结束）", example = "0")
    private String status;

    /** 课程类型（理论/实践） */
    @ApiModelProperty(value = "课程类型",example = "0")
    private String type;

    /** 课程关联的学习资料列表 */
    private List<DrivingLearningMaterialsVo>drivingLearningMaterialsVos;

}