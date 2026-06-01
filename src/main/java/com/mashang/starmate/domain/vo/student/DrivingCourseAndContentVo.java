package com.mashang.starmate.domain.vo.student;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 课程内容详情VO
 * <p>
 * 用于学员端课程学习页面展示单个课程内容的详细信息，
 * 包括教学内容、视频、课程导航（上一节/下一节）等。
 * 对应接口：学员端-课程学习-课程内容详情查询。
 * </p>
 *
 * @author StarMate
 */
@Data
public class DrivingCourseAndContentVo {
    /** 课程内容ID */
    @ApiModelProperty(value = "内容ID", example = "1001")
    private Integer contentId;

    /** 课程内容名称 */
    @ApiModelProperty(value = "内容名称", example = "科目一考试视频")
    private String contectName;

    /** 课程内容的时长（单位：秒） */
    @ApiModelProperty(value = "内容时长（秒）", example = "3600")
    private Long contentTime;

    /** 课程内容的文字描述说明 */
    @ApiModelProperty(value = "课程内容描述", example = "本节讲解交通规则...")
    private String courseContect;

    /** 教学视频文件路径URL */
    @ApiModelProperty(value = "教学视频路径", example = "/video/lesson1.mp4")
    private String ipstructionalVideo;

    /** 教学视频的文字解释说明 */
    @ApiModelProperty(value = "教学视频解释")
    private String videoExplain;

    /** 上一节课程内容的ID（用于课程导航） */
    @ApiModelProperty("上一节id")
    private Long prevContentId;

    /** 下一节课程内容的ID（用于课程导航） */
    @ApiModelProperty("下一节id")
    private Long nextContentId;

}
