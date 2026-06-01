package com.mashang.starmate.domain.vo.export;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import lombok.Data;

/**
 * 学员信息导出VO
 *
 * @author StarMate
 */
@Data
public class StudentExportVo {

    @ExcelProperty("学员ID")
    private Long studentId;

    @ExcelProperty("学员姓名")
    private String studentName;

    @ExcelProperty("手机号码")
    private String phone;

    @ExcelProperty("紧急联系人")
    private String emergencyPhone;

    @ExcelProperty("身份证号")
    private String idNumber;

    @ExcelProperty("驾驶证类型")
    private String driverLicenseName;

    @ExcelProperty("学员状态")
    private String status;

    @ExcelProperty("当前科目")
    private String subjectName;

    @ExcelProperty("已完成学时")
    private String finishedHours;

    @ExcelProperty("学习状态")
    private String studyStatus;

    @ExcelProperty("教练姓名")
    private String instructorName;

    @ExcelProperty("教练电话")
    private String instructorPhone;

    @ExcelProperty("教练评分")
    private Double score;

    @ExcelProperty("创建时间")
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    private java.util.Date createTime;
}
