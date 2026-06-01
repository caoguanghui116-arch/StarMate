package com.mashang.starmate.domain.vo.student;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 课程标签VO
 * <p>
 * 用于学员端课程学习页面展示课程属性的标签分类，
 * 每个标签下包含具体的课程内容列表。
 * 作为树形结构中的中间层：课程属性 -> 标签 -> 课程内容。
 * 对应接口：学员端-课程学习-课程标签列表查询。
 * </p>
 *
 * @author StarMate
 */
@Data
public class DrivingCourseLabelVo {
    /** 标签ID */
    @ApiModelProperty(value = "标签ID", example = "1", required = true)
    private Integer lableId;

    /** 标签名称 */
    @ApiModelProperty(value = "标签名称", example = "道路交通安全法规", required = true)
    private String lableName;

    /** 该标签下的课程内容列表 */
    private List<DrivingCourseContextVo>list;
}
