package com.mashang.starmate.domain.vo.student;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 课程内容列表项VO
 * <p>
 * 用于学员端课程学习页面展示课程标签下的内容列表，
 * 每个条目包含内容基本信息及学员的学习完成状态。
 * 对应接口：学员端-课程学习-课程内容列表查询。
 * </p>
 *
 * @author StarMate
 */
@Data
public class DrivingCourseContextVo {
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

    /** 该小节的学习完成状态（0=已学，1=正在学，2=未学） */
    @ApiModelProperty(value = "小节完成状态",example = "学习状态(0 已学,1 正在学, 2 未学)")
    private String finishStatus;
}
