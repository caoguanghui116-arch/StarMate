package com.mashang.starmate.domain.vo.student;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 课程属性与内容VO
 * <p>
 * 用于学员端课程学习页面展示课程属性列表，每个属性包含课程类型、
 * 总时长、学习进度和标签列表等。帮助学员了解课程结构和学习进度。
 * 对应接口：学员端-课程学习-课程属性列表查询。
 * </p>
 *
 * @author StarMate
 */
@Data
@ApiModel(description = "驾校课程属性与内容关联信息")
public class DrivingCourseAttributeVO  {

    /** 课程属性ID */
    @ApiModelProperty(value = "属性ID", example = "1", required = true)
    private Integer attributeId;

    /** 课程属性名称 */
    @ApiModelProperty(value = "属性名称", example = "道路交通安全法规", required = true)
    private String attributeName;

    /** 课程类型（0=理论，1=实操） */
    @ApiModelProperty(value = "类型", example = "1", notes = "0-理论, 1-实操")
    private String type;

    /** 课程总时长 */
    @ApiModelProperty(value = "总时长", example = "12小时")
    private String totalTime;

    /** 课程包含的内容数量 */
    @ApiModelProperty(value = "课程数量")
    private String courseCount;

    /** 当前学员已完成的进度数量 */
    @ApiModelProperty(value = "完成进度数量")
    private String finish;

    /** 学习该课程的总人数 */
    @ApiModelProperty(value = "学习人数")
    private String studyPersonTotal;

    /** 当前学员的学习完成百分比 */
    @ApiModelProperty(value = "完成百分比")
    private String percentage;

    /** 课程下的标签分类列表 */
    private List<DrivingCourseLabelVo> drivingCourseLabelVoList;



}