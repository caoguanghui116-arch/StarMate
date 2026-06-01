package com.mashang.starmate.domain.vo.export;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.alibaba.excel.annotation.format.NumberFormat;
import lombok.Data;

/**
 * 预约记录导出VO
 *
 * @author StarMate
 */
@Data
public class AppointmentExportVo {

    @ExcelProperty("预约ID")
    private Long appointmentId;

    @ExcelProperty("学员姓名")
    private String studentName;

    @ExcelProperty("手机号码")
    private String phone;

    @ExcelProperty("教练姓名")
    private String instructorName;

    @ExcelProperty("车牌号")
    private String plateNumber;

    @ExcelProperty("科目名称")
    private String subjectName;

    @ExcelProperty("科目标签")
    private String tag;

    @ExcelProperty("地点名称")
    private String locationName;

    @ExcelProperty("预约状态")
    private String status;

    @ExcelProperty("报名时间")
    @DateTimeFormat("yyyy-MM-dd")
    private java.util.Date createTime;

    @ExcelProperty("预约开始时间")
    @DateTimeFormat("yyyy-MM-dd HH:mm")
    private java.util.Date startTime;

    @ExcelProperty("预约结束时间")
    @DateTimeFormat("yyyy-MM-dd HH:mm")
    private java.util.Date endTime;
}
