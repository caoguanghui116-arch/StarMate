package com.mashang.starmate.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 驾校课程实体类
 * 映射数据库表：driving_course（课程表）
 * 用于管理驾校开设的培训课程信息，如基础班、VIP班、周末班等
 * Jackson注解：@JsonInclude(JsonInclude.Include.NON_NULL) — 序列化时忽略null值字段
 *
 * @author StarMate
 */
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "课程表")
public class DrivingCourse {

    /**
     * 课程ID（主键）
     * MyBatis Plus注解：@TableId(type = IdType.AUTO) — 主键自增策略
     */
    @TableId(type = IdType.AUTO)
    private Long courseId;

    /**
     * 课程名称
     * 必填。如"普通班C1"、"VIP班C2"、"周末班"等
     */
    private String courseName;

    /**
     * 总学时
     * 该课程包含的总培训学时数，如"78学时"
     */
    private String allHours;

    /**
     * 课程类型
     * 取值范围：如"普通班"、"VIP班"、"周末班"、"速成班"等
     */
    private String type;

    /**
     * 删除标志
     * 取值范围：0=正常（未删除）, 2=已删除
     * 默认值：0
     */
    private String delFlag;

    /**
     * 课程状态
     * 取值范围：0=正常（可用）, 1=停用（不可选报）
     * 默认值：0
     */
    private String status;

    /**
     * 人数限制
     * 该课程每批次可容纳的学员人数上限
     */
    private String personCount;
}
