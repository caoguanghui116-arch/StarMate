package com.mashang.starmate.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

/**
 * 驾校学习资料实体类
 * 映射数据库表：driving_learning_materials（学习资料表）
 * 用于管理驾校提供的学习资料，如教材、视频合集、题库等
 *
 * @author StarMate
 */
@Data
public class DrivingLearningMaterials {

    /**
     * 资料ID（主键）
     * MyBatis Plus注解：@TableId(type = IdType.AUTO) — 主键自增策略
     */
    @TableId(type = IdType.AUTO)
    private Long materialsId;

    /**
     * 资料名称
     * 必填。学习资料的名称，如"科目一题库"、"科目二教学视频"等
     */
    private String materialsName;

    /**
     * 课程ID
     * 关联课程表(driving_course)，标识该资料所属的课程
     */
    private Long courseId;

    /**
     * 删除标志
     * 取值范围：0=正常（未删除）, 2=已删除
     * 默认值：0
     */
    private String delFlag;
}
