package com.mashang.starmate.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

/**
 * 课程属性用户关联实体类
 * 映射数据库表：driving_attribute_userid（课程属性与用户关联表）
 * 用于记录用户（学员）与课程属性之间的关联关系
 * 如：记录某个学员在某个课程属性上的学习进度值
 *
 * @author StarMate
 */
@Data
public class DrivingAttributeUserid {

    /**
     * 属性用户关联ID（主键）
     * MyBatis Plus注解：@TableId(type = IdType.AUTO) — 主键自增策略
     */
    @TableId(type = IdType.AUTO)
    private Long attributeUserId;

    /**
     * 课程属性ID
     * 关联课程属性表(driving_course_attribute)，标识关联的属性定义
     */
    private Long attributeId;

    /**
     * 用户ID
     * 关联系统用户表(sys_user)，标识关联的用户（学员）
     */
    private Long userId;

    /**
     * 删除标志
     * 取值范围：0=正常（未删除）, 2=已删除
     * 默认值：0
     */
    private String delFlag;
}
