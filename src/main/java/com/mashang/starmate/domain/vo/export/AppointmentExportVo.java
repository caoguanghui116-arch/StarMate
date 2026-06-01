package com.mashang.starmate.domain.vo.export;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.alibaba.excel.annotation.format.NumberFormat;
import lombok.Data;

/**
 * 预约记录导出VO
 * <p>
 * 用于管理端导出学员的预约记录数据到Excel文件。
 * 对应接口：管理端-预约管理-导出预约记录。
 * </p>
 *
 * @author StarMate
 */
@Data
public class AppointmentExportVo {

    /** 预约记录的唯一标识ID */
    @ExcelProperty("预约ID")
    private Long appointmentId;

    /** 预约该时间段的学员姓名 */
    @ExcelProperty("学员姓名")
    private String studentName;

    /** 学员的手机号码 */
    @ExcelProperty("手机号码")
    private String phone;

    /** 被预约的教练姓名 */
    @ExcelProperty("教练姓名")
    private String instructorName;

    /** 教练车辆的车牌号 */
    @ExcelProperty("车牌号")
    private String plateNumber;

    /** 预约所属科目名称（如科目二、科目三） */
    @ExcelProperty("科目名称")
    private String subjectName;

    /** 科目标签（如倒车入库、侧方停车等） */
    @ExcelProperty("科目标签")
    private String tag;

    /** 培训地点名称 */
    @ExcelProperty("地点名称")
    private String locationName;

    /** 预约状态（如：已预约、已完成、已取消） */
    @ExcelProperty("预约状态")
    private String status;

    /** 报名创建时间，格式yyyy-MM-dd */
    @ExcelProperty("报名时间")
    @DateTimeFormat("yyyy-MM-dd")
    private java.util.Date createTime;

    /** 预约时间段的开始时间，格式yyyy-MM-dd HH:mm */
    @ExcelProperty("预约开始时间")
    @DateTimeFormat("yyyy-MM-dd HH:mm")
    private java.util.Date startTime;

    /** 预约时间段的结束时间，格式yyyy-MM-dd HH:mm */
    @ExcelProperty("预约结束时间")
    @DateTimeFormat("yyyy-MM-dd HH:mm")
    private java.util.Date endTime;
}
