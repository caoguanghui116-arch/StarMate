package com.mashang.starmate.domain.vo.export;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.alibaba.excel.annotation.format.NumberFormat;
import lombok.Data;

/**
 * 账单记录导出VO
 * <p>
 * 用于管理端导出财务账单记录数据到Excel文件。
 * 对应接口：管理端-财务管理-导出账单记录。
 * </p>
 *
 * @author StarMate
 */
@Data
public class BillRecordExportVo {

    /** 账单记录的唯一标识ID */
    @ExcelProperty("记录ID")
    private Long recordId;

    /** 产生该账单的用户姓名（可能是学员或教练） */
    @ExcelProperty("用户名称")
    private String userName;

    /** 收费项目名称（如培训费、考试费、补考费等） */
    @ExcelProperty("收费项目")
    private String chargeItem;

    /** 最终支付金额，单位为元，保留两位小数 */
    @ExcelProperty("金额（元）")
    @NumberFormat("#.##")
    private String finalAmount;

    /** 用户角色名称（学员/教练） */
    @ExcelProperty("用户角色")
    private String roleName;

    /** 支付方式（如支付宝、微信、现金等） */
    @ExcelProperty("支付方式")
    private String paymentMethod;

    /** 支付完成时间，格式yyyy-MM-dd HH:mm:ss */
    @ExcelProperty("支付时间")
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    private java.util.Date paymentTime;
}
