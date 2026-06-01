package com.mashang.starmate.domain.entity;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.mashang.starmate.common.annotation.Excel;
import lombok.Data;

import java.util.Date;

/**
 * 驾校账单记录实体类
 * 映射数据库表：driving_bill_record（账单记录表）
 * 用于记录学员的账单/发票记录信息，支持Excel导入导出
 * EasyExcel注解：@ExcelProperty — 标注Excel导出时的列名
 * 自定义注解：@Excel — 业务层Excel字段标注
 *
 * @author StarMate
 */
@Data
public class DrivingBillRecord {

    /**
     * 记录ID（主键）
     * MyBatis Plus注解：@TableId(type = IdType.AUTO) — 主键自增策略
     * EasyExcel注解：@ExcelProperty("记录表id") — Excel导出时的列标题
     */
    @TableId(type = IdType.AUTO)
    @Excel(name = "记录表id")
    @ExcelProperty("记录表id")
    private Long recordId;

    /**
     * 支付ID
     * 关联支付表(driving_pay)，标识关联的支付记录
     * 用于账单与支付的一对一关联
     */
    @Excel(name = "支付id")
    @ExcelProperty("支付id")
    private Long payId;

    /**
     * 用户ID
     * 关联系统用户表(sys_user)，标识账单所属的用户
     */
    @Excel(name = "用户id")
    @ExcelProperty("用户id")
    private Long userId;

    /**
     * 收费项目ID
     * 关联收费项目表(driving_charge_ltem)，标识账单关联的收费项目
     */
    @Excel(name = "项目id")
    @ExcelProperty("项目id")
    private Long chargeLtemId;

    /**
     * 角色ID
     * 关联角色表(sys_role)，标识用户在系统中的角色
     * 用于权限控制和数据隔离
     */
    @Excel(name = "角色id")
    @ExcelProperty("角色id")
    private Long roleId;

    /**
     * 删除标志
     * 取值范围：0=正常（存在）, 2=已删除
     * 默认值：0
     * EasyExcel注解：readConverterExp = "0=存在,2=删除" — Excel导入时自动转换
     */
    @Excel(name = "删除标志", readConverterExp = "0=存在,2=删除")
    @ExcelProperty("删除标志")
    private String delFlag;

    /**
     * 创建时间
     * 账单记录创建的时间，由系统自动填充
     * @DateTimeFormat：EasyExcel日期格式化注解，格式为yyyy-MM-dd HH:mm:ss
     */
    @Excel(name = "创建时间", dateFormat = "yyyy-MM-dd HH:mm:ss")
    @ExcelProperty("创建时间")
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    private Date createTime;
}
