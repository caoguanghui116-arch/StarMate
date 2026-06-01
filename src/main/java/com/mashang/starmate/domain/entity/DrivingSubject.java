package com.mashang.starmate.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

/**
 * 驾校科目实体类
 * 映射数据库表：driving_subject（培训科目表）
 * 用于定义驾驶培训的考试科目
 * 如：科目一(道路交通安全法律、法规和相关知识)
 *     科目二(场地驾驶技能)
 *     科目三(道路驾驶技能)
 *     科目四(安全文明驾驶常识)
 * Jackson注解：@JsonInclude(JsonInclude.Include.NON_NULL) — 序列化时忽略null值字段
 *
 * @author StarMate
 */
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DrivingSubject {

    /**
     * 科目ID（主键）
     * MyBatis Plus注解：@TableId(type = IdType.AUTO) — 主键自增策略
     */
    @TableId(type = IdType.AUTO)
    private Long subjectId;

    /**
     * 科目名称
     * 必填。如"科目一"、"科目二"、"科目三"、"科目四"
     */
    private String subjectName;

    /**
     * 科目标签
     * 用于分组或筛选的标签，如"理论"、"实操"等
     */
    private String tag;

    /**
     * 删除标志
     * 取值范围：0=正常（未删除）, 2=已删除
     * 默认值：0
     */
    private String delFlag;
}
