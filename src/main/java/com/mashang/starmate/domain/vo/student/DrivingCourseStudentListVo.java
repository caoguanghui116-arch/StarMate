package com.mashang.starmate.domain.vo.student;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 学员端课程列表VO
 * <p>
 * 用于学员端课程中心页面展示所有可选课程的分类列表，
 * 每个课程条目包含简介、学习进度等信息。
 * 对应接口：学员端-课程中心-课程列表查询。
 * </p>
 *
 * @author StarMate
 */
@Data
public class DrivingCourseStudentListVo {
    /** 课程属性ID */
    @ApiModelProperty(value = "课程ID", example = "1", required = true)
    private Integer attributeId;

    /** 课程属性名称 */
    @ApiModelProperty(value = "课程属性名称", example = "道路交通安全法规", required = true)
    private String attributeName;

    /** 课程简介/介绍文字 */
    @ApiModelProperty(value = "课程简介", example = "道路交通安全法规是学习驾照考试的必备课程内容")
    private String Introduction;

    /** 课程总时长 */
    @ApiModelProperty(value = "总时长", example = "12小时")
    private String totalTime;

    /** 课程包含的内容小节数量 */
    @ApiModelProperty(value = "课程数量")
    private String courseCount;

    /** 学习该课程的总人数 */
    @ApiModelProperty(value = "学习人数")
    private String studyPersonTotal;

    /** 当前学员的学习完成百分比 */
    @ApiModelProperty(value = "完成百分比")
    private String percentage;

    /** 课程的标签分类信息 */
    @ApiModelProperty(value = "课程标签")
    private String attributeLabel;
}
