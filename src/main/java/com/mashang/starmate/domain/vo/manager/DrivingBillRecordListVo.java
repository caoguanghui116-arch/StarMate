package com.mashang.starmate.domain.vo.manager;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 账单记录列表VO
 * <p>
 * 用于管理端财务管理页面展示账单记录列表，每行对应一笔财务流水记录。
 * 包含收入（正数）和支出（负数）两种类型的数据。
 * 对应接口：管理端-财务管理-账单记录列表查询。
 * </p>
 *
 * @author StarMate
 */
@Data
@ApiModel(description = "账单记录列表返回对象")
public class DrivingBillRecordListVo {

    /** 财务账单记录的唯一标识ID */
    @ApiModelProperty(value = "财务记录ID", example = "1")
    private Long recordId;

    /** 产生该账单的用户姓名（学员或教练） */
    @ApiModelProperty(value = "用户名称", example = "张三")
    private String userName;

    /** 收费项目名称（如科目一培训费、补考费等） */
    @ApiModelProperty(value = "收费项目", example = "科目一培训费")
    private String chargeItem;

    /** 金额（以分为单位，避免浮点精度问题） */
    @ApiModelProperty(value = "金额（分）", example = "500000")
    private Long amount;

    /** 格式化后的金额展示（正数为收入，负数为支出/退款） */
    @ApiModelProperty(value = "金额", example = "+500000或者_50000")
    private String finalAmount;

    /** 用户角色名称（学生/教练） */
    @ApiModelProperty(value = "用户角色", example = "学生")
    private String roleName;

    /** 支付方式（支付宝、微信、现金等） */
    @ApiModelProperty(value = "支付方式", example = "支付宝")
    private String paymentMethod;

    /** 支付完成时间，格式化北京时间 */
    @ApiModelProperty(value = "支付时间", example = "2024-01-15 10:30:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date paymentTime;

}