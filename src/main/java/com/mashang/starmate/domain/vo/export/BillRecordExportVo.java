package com.mashang.starmate.domain.vo.export;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.alibaba.excel.annotation.format.NumberFormat;
import lombok.Data;

/**
 * 账单记录导出VO
 *
 * @author StarMate
 */
@Data
public class BillRecordExportVo {

    @ExcelProperty("记录ID")
    private Long recordId;

    @ExcelProperty("用户名称")
    private String userName;

    @ExcelProperty("收费项目")
    private String chargeItem;

    @ExcelProperty("金额（元）")
    @NumberFormat("#.##")
    private String finalAmount;

    @ExcelProperty("用户角色")
    private String roleName;

    @ExcelProperty("支付方式")
    private String paymentMethod;

    @ExcelProperty("支付时间")
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    private java.util.Date paymentTime;
}
