package com.mashang.starmate.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

/**
 * 驾校章节实体类
 * 映射数据库表：driving_chapter（课程章节表）
 * 用于管理课程的章节划分，每个课程包含多个章节
 * 如"科目二"课程下的"倒车入库"、"侧方停车"等章节
 *
 * @author StarMate
 */
@Data
public class DrivingChapter {

    /**
     * 章节ID（主键）
     * MyBatis Plus注解：@TableId(type = IdType.AUTO) — 主键自增策略
     */
    @TableId(type = IdType.AUTO)
    private Long chapterId;

    /**
     * 课程ID
     * 关联课程表(driving_course)，标识该章节所属的课程
     */
    private Long courseId;

    /**
     * 章节名称
     * 必填。如"倒车入库"、"侧方停车"、"坡道定点停车和起步"等
     */
    private String chapterName;

    /**
     * 删除标志
     * 取值范围：0=正常（未删除）, 2=已删除
     * 默认值：0
     */
    private String delFlag;
}
