package com.mashang.starmate.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 教练时间段计划实体类
 * 映射数据库表：driving_coach_time_schedule（教练时间安排表）
 * 用于管理教练的每日工作时间段安排，供学员预约时参考
 * Jackson注解：@JsonFormat — 指定JSON序列化时的日期时间格式
 *
 * @author StarMate
 */
@Data
public class DrivingCoachTimeSchedule {

    /**
     * 教练ID
     * 关联教练表(driving_instructor)，标识该时间段所属的教练
     * 字符串类型，可能是教练ID或教练姓名标识
     */
    private String instructorId;

    /**
     * 时间段计划ID（主键）
     * MyBatis Plus注解：@TableId(type = IdType.AUTO) — 主键自增策略
     */
    @TableId(type = IdType.AUTO)
    private Long scheduleId;

    /**
     * 用户ID
     * 关联系统用户表(sys_user)
     */
    private Long userId;

    /**
     * 开始时间
     * 该时间段的开始时间
     * @JsonFormat：JSON序列化格式为"yyyy-MM-dd HH:mm:ss"，时区为GMT+8（北京时间）
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime startTime;

    /**
     * 结束时间
     * 该时间段的结束时间
     * @JsonFormat：JSON序列化格式为"yyyy-MM-dd HH:mm:ss"，时区为GMT+8（北京时间）
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime endTime;

    /**
     * 时间段状态
     * 取值范围：
     *   0=空闲（可预约）
     *   1=已预约（已被学员预约）
     *   2=不可用（教练休息或休假）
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
     * 预约人数
     * 该时间段已预约的学员人数或可容纳人数
     */
    private String person;
}
