package com.mashang.starmate.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

/**
 * 课程学习记录实体类
 * 映射数据库表：driving_course_record（课程学习记录表）
 * 用于记录学员对课程内容的学习进度
 * 记录学员学习某个内容的时长、完成状态等
 *
 * @author StarMate
 */
@Data
public class DrivingCourseRecord {

    /**
     * 记录ID（主键）
     * MyBatis Plus注解：@TableId(type = IdType.AUTO) — 主键自增策略
     */
    @TableId(type = IdType.AUTO)
    private Long recordId;

    /**
     * 用户ID
     * 关联系统用户表(sys_user)，标识学习的学员
     */
    private Long userId;

    /**
     * 内容ID
     * 关联学习内容表(driving_content)，标识学习的具体内容
     */
    private Long contentId;

    /**
     * 已完成学时
     * 学员在该内容上已完成的学时数，如"2.5学时"
     */
    private String finishedHours;

    /**
     * 学习状态
     * 取值范围：
     *   0=未开始
     *   1=学习中
     *   2=已完成
     * 默认值：0
     */
    private String status;

    /**
     * 删除标志
     * 取值范围：0=正常（未删除）, 2=已删除
     * 默认值：0
     */
    private String delFlag;

    /**
     * 学员ID
     * 关联学员表(driving_student)，标识学习的学员
     */
    private Long studentId;
}
