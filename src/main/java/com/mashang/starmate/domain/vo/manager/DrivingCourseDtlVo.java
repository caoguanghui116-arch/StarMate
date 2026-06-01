package com.mashang.starmate.domain.vo.manager;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 驾驶课程详情VO
 * <p>
 * 用于管理端课程管理页面展示单个课程的详细信息，包括课程基本信息、
 * 课程类型、总课时、人数以及课程下的章节列表。
 * 对应接口：管理端-课程管理-课程详情查询。
 * </p>
 *
 * @author StarMate
 */
@Data
@ApiModel(value = "DrivingCourseDtlVo", description = "驾驶课程详情响应对象")
public class DrivingCourseDtlVo {

    /** 课程ID */
    @ApiModelProperty(value = "课程ID", example = "1")
    private Integer courseId;

    /** 课程名称 */
    @ApiModelProperty(value = "课程名称", example = "科目一理论课程")
    private String courseName;

    /** 课程类型（0=理论课程，1=实践课程） */
    @ApiModelProperty(value = "课程类型（0=理论课程，1=实践课程）", example = "0")
    private String type;

    /** 课程总课时数 */
    @ApiModelProperty(value = "总课时", example = "10")
    private String allHours;

    /** 课程可容纳人数 */
    @ApiModelProperty(value = "人数", example = "5")
    private String personCount;

    /** 课程下的章节列表（章节-小节树形结构） */
    private List<DrivingChapterDtlVo>chapterDtlVos;
}