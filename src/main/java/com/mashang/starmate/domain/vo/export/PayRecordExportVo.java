package com.mashang.starmate.domain.vo.export;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.alibaba.excel.annotation.format.NumberFormat;
import lombok.Data;

/**
 * 支付记录导出VO
 *
 * @author StarMate
 */
@Data
public class PayRecordExportVo {

    @ExcelProperty("支付ID")
    private Long payId;

    @ExcelProperty("支付编号")
    private String payNo;

    @ExcelProperty("用户ID")
    private Long userId;

    @ExcelProperty("车牌号")
    private String plateNumber;

    @ExcelProperty("收费项目")
    private String chargeLtemName;

    @ExcelProperty("金额（元）")
    @NumberFormat("#.##")
    private Double amount;

    @ExcelProperty("详细说明")
    private String detailedExplanation;

    @ExcelProperty("支付类型")
    private String payType;

    @ExcelProperty("状态")
    private String status;

    @ExcelProperty("创建时间")
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    private java.util.Date createTime;
}
