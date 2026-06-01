package com.mashang.starmate.domain.entity;

import lombok.Data;

import java.util.Date;

/**
 * 教练周计划实体类
 * 映射数据库表：coach_weekly_schedule（教练周计划表）
 * 用于管理教练的每周工作安排，按星期几和时间段划分
 * 供学员预约时查看教练的每周可用时间
 *
 * @author StarMate
 */
@Data
public class CoachWeeklySchedule {

    /**
     * 周计划ID（主键）
     * 周计划记录的唯一标识
     */
    private Integer id;

    /**
     * 教练ID
     * 关联教练表(driving_instructor)，标识该周计划所属的教练
     */
    private Integer instructorId;

    /**
     * 星期几
     * 取值范围：1=周一, 2=周二, 3=周三, 4=周四, 5=周五, 6=周六, 7=周日
     */
    private Integer weekDay;

    /**
     * 时间段
     * 表示当天的第几个时段
     * 取值范围：如1=上午第一时段(8:00-10:00), 2=上午第二时段(10:00-12:00),
     *             3=下午第一时段(13:00-15:00), 4=下午第二时段(15:00-17:00)
     */
    private Integer timeSlot;

    /**
     * 状态
     * 取值范围：
     *   0=空闲（可预约）
     *   1=已预约
     *   2=休息（不可预约）
     * 默认值：0
     */
    private Integer status;

    /**
     * 创建时间
     * 周计划记录的创建时间
     */
    private Date createdAt;

    /**
     * 更新时间
     * 周计划记录的最后更新时间
     */
    private Date updatedAt;
}
