package com.mashang.starmate.domain.vo.manager;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;
/**
 * 课程章节课时VO
 * <p>
 * 用于管理端课程管理返回课程章节详情，包含章节下的所有小节列表。
 * 采用树形结构：课程 -> 章(Chapter) -> 小节(Section)。
 * 对应接口：管理端-课程管理-课程详情/章节列表。
 * </p>
 *
 * @author StarMate
 */
@Data
public class DrivingChapterDtlVo {
    /** 章节ID */
    @Schema(description = "章节ID", example = "1")
    private Integer chapterId;

    /** 章节名称 */
    @Schema(description = "章节名称", example = "第一章 道路交通安全")
    private String chapterName;

    /** 该章节下的小节列表 */
    private List<DrivingSectionDtlVo>drivingSectionDtlVos;
}
