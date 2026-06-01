package com.mashang.starmate.domain.vo.manager;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 课程小节详情VO
 * <p>
 * 用于管理端课程管理中展示课程章节下的小节详情信息。
 * 每个小节包含教学内容、图片等学习资料。
 * 与DrivingChapterDtlVo组成章-节树形结构。
 * 对应接口：管理端-课程管理-章节详情/小节列表。
 * </p>
 *
 * @author StarMate
 */
@Data
public class DrivingSectionDtlVo{
    /** 小节ID */
    @ApiModelProperty(value = "小节ID", example = "1")
    private Integer sectionId;

    /** 所属章节ID */
    @ApiModelProperty(value = "章ID", example = "1")
    private Integer chapterId;

    /** 小节名称 */
    @ApiModelProperty(value = "小节名称", example = "道路交通安全法基本原则")
    private String sectionName;

    /** 小节内容解释说明 */
    @ApiModelProperty(value = "小节解释", example = "道路交通安全法基本原则...")
    private String sectionExplain;

    /** 教学图片URL */
    @ApiModelProperty(value = "教学图片URL", example = "https://cn.bing.com/im...")
    private String picture;

    /** 教学图片的文字解释说明 */
    @ApiModelProperty(value = "教学图片解释")
    private String pictureExplain;
}

