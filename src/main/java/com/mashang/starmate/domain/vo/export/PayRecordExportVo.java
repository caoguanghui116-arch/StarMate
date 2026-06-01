package com.mashang.starmate.domain.vo.export;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.alibaba.excel.annotation.format.NumberFormat;
import lombok.Data;

/**
 * 支付记录导出VO
 * <p>
 * 用于管理端导出支付记录数据到Excel文件。
 * 对应接口：管理端-财务管理-导出支付记录。
 * </p>
 *
 * @author StarMate
 */
@Data
public class PayRecordExportVo {

    /** 支付记录的唯一标识ID */
    @ExcelProperty("支付ID")
    private Long payId;

    /** 支付业务编号（如支付宝/微信交易流水号） */
    @ExcelProperty("支付编号")
    private String payNo;

    /** 发起支付的用户ID */
    @ExcelProperty("用户ID")
    private Long userId;

    /** 关联的教练车辆车牌号 */
    @ExcelProperty("车牌号")
    private String plateNumber;

    /** 收费项目名称（如培训费、补考费等） */
    @ExcelProperty("收费项目")
    private String chargeLtemName;

    /** 支付金额，单位为元，保留两位小数 */
    @ExcelProperty("金额（元）")
    @NumberFormat("#.##")
    private Double amount;

    /** 支付记录的详细说明或备注信息 */
    @ExcelProperty("详细说明")
    private String detailedExplanation;

    /** 支付类型（如全额支付、分期支付等） */
    @ExcelProperty("支付类型")
    private String payType;

    /** 支付状态（如待支付、已支付、已退款） */
    @ExcelProperty("状态")
    private String status;

    /** 支付记录创建时间，格式yyyy-MM-dd HH:mm:ss */
    @ExcelProperty("创建时间")
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    private java.util.Date createTime;
}
