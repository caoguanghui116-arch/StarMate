package com.mashang.starmate.domain.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.util.Date;

/**
 * 驾校支付实体类
 * 映射数据库表：driving_pay（支付记录表）
 * 用于记录学员的缴费支付信息，包括支付方式、支付状态、账单状态等
 *
 * @author StarMate
 */
@Data
public class DrivingPay {

    /**
     * 支付ID（主键）
     * MyBatis Plus注解：@TableId(type = IdType.AUTO) — 主键自增策略
     */
    @TableId(type = IdType.AUTO)
    private Long payId;

    /**
     * 用户ID
     * 关联系统用户表(sys_user)，标识支付的用户
     */
    private Long userId;

    /**
     * 收费项目ID
     * 关联收费项目表(driving_charge_ltem)，标识支付的收费项目
     */
    private Long chargeLtemId;

    /**
     * 详细说明
     * 支付的具体描述或备注信息
     */
    private String detailedExplanation;

    /**
     * 支付方式
     * 取值范围：微信支付、支付宝、银行卡、现金等
     */
    private String payType;

    /**
     * 删除标志
     * 取值范围：0=正常（未删除）, 2=已删除
     * 默认值：0
     */
    private String delFlag;

    /**
     * 创建时间
     * 支付记录创建的时间，由系统自动填充
     */
    private Date createTime;

    /**
     * 支付流水号
     * 系统生成的唯一支付编号，用于对账和查询
     */
    private String payNo;

    /**
     * 支付状态
     * 取值范围：
     *   0=待支付
     *   1=支付成功
     *   2=支付失败
     *   3=已退款
     * 默认值：0
     */
    private String status;

    /**
     * 账单状态
     * 取值范围：
     *   0=未开票
     *   1=已开票
     *   2=开票中
     * 默认值：0
     */
    private String billStatus;
}
