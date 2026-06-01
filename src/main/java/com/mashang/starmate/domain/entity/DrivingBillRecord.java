package com.mashang.starmate.domain.entity;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.ruoyi.common.annotation.Excel;
import lombok.Data;

import java.util.Date;

@Data
public class DrivingBillRecord {

    @TableId(type = IdType.AUTO)
    @Excel(name = "记录表id")
    @ExcelProperty("记录表id")
    private Long recordId;

    @Excel(name = "支付id")
    @ExcelProperty("支付id")
    private Long payId;

    @Excel(name = "用户id")
    @ExcelProperty("用户id")
    private Long userId;

    @Excel(name = "项目id")
    @ExcelProperty("项目id")
    private Long chargeLtemId;

    @Excel(name = "角色id")
    @ExcelProperty("角色id")
    private Long roleId;

    @Excel(name = "删除标志", readConverterExp = "0=存在,2=删除")
    @ExcelProperty("删除标志")
    private String delFlag;

    @Excel(name = "创建时间", dateFormat = "yyyy-MM-dd HH:mm:ss")
    @ExcelProperty("创建时间")
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    private Date createTime;
}
