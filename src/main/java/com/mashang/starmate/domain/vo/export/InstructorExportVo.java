package com.mashang.starmate.domain.vo.export;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.alibaba.excel.annotation.format.NumberFormat;
import lombok.Data;

/**
 * 教练信息导出VO
 *
 * @author StarMate
 */
@Data
public class InstructorExportVo {

    @ExcelProperty("教练ID")
    private Long instructorId;

    @ExcelProperty("教练姓名")
    private String instructorName;

    @ExcelProperty("手机号码")
    private String phone;

    @ExcelProperty("身份证号")
    private String idNumber;

    @ExcelProperty("教练证号")
    private String instructorNo;

    @ExcelProperty("入职时间")
    @DateTimeFormat("yyyy-MM-dd")
    private java.util.Date entryDate;

    @ExcelProperty("教学年限")
    private String teachingYears;

    @ExcelProperty("擅长科目")
    private String goodSubject;

    @ExcelProperty("准教类型")
    private String driverLicenseName;

    @ExcelProperty("教练状态")
    private String status;

    @ExcelProperty("教练评分")
    private Double score;

    @ExcelProperty("学生数量")
    private Long studentNum;
}
