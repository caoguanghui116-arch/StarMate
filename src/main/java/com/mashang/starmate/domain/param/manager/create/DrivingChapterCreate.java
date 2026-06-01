package com.mashang.starmate.domain.param.manager.create;

import lombok.Data;

/**
 * 章节创建参数DTO
 * 用于：管理端 - 创建课程章节接口
 * 管理员为课程添加新的教学章节
 *
 * @author StarMate
 */
@Data
public class DrivingChapterCreate {

    /**
     * 课程ID
     * 必填。关联课程表(driving_course)，指定该章节所属的课程
     */
    private Long courseId;

    /**
     * 章节名称
     * 必填。如"倒车入库"、"侧方停车"、"坡道定点停车和起步"等
     */
    private String chapterName;
}
