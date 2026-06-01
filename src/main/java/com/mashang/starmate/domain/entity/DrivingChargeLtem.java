package com.mashang.starmate.domain.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

/**
 * 收费项目实体类
 * 映射数据库表：driving_charge_ltem（收费项目表）
 * 注意：类名和表名中的"Ltem"为英文拼写变体（Item的变体）
 * 用于管理驾校的收费项目定义，如报名费、培训费、考试费、补考费等
 *
 * @author StarMate
 */
@Data
public class DrivingChargeLtem {

    /**
     * 收费项目ID（主键）
     * MyBatis Plus注解：@TableId(type = IdType.AUTO) — 主键自增策略
     */
    @TableId(type = IdType.AUTO)
    private Long chargeLtemId;

    /**
     * 收费项目名称
     * 必填。如"报名费"、"C1培训费"、"科目二补考费"等
     */
    private String chargeLtemName;

    /**
     * 收费金额
     * 必填。该收费项目的金额，单位为元
     * 类型为double，支持小数（如0.5元）
     */
    private double amount;

    /**
     * 删除标志
     * 取值范围：0=正常（未删除）, 2=已删除
     * 默认值：0
     */
    private String delFlag;
}
