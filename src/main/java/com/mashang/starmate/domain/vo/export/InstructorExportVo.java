package com.mashang.starmate.domain.vo.export;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.alibaba.excel.annotation.format.NumberFormat;
import lombok.Data;

/**
 * 教练信息导出VO
 * <p>
 * 用于管理端导出教练信息数据到Excel文件。
 * 对应接口：管理端-教练管理-导出教练列表。
 * </p>
 *
 * @author StarMate
 */
@Data
public class InstructorExportVo {

    /** 教练的唯一标识ID */
    @ExcelProperty("教练ID")
    private Long instructorId;

    /** 教练的真实姓名 */
    @ExcelProperty("教练姓名")
    private String instructorName;

    /** 教练的手机号码 */
    @ExcelProperty("手机号码")
    private String phone;

    /** 教练的身份证号码 */
    @ExcelProperty("身份证号")
    private String idNumber;

    /** 教练资格证书编号 */
    @ExcelProperty("教练证号")
    private String instructorNo;

    /** 教练的入职日期，格式yyyy-MM-dd */
    @ExcelProperty("入职时间")
    @DateTimeFormat("yyyy-MM-dd")
    private java.util.Date entryDate;

    /** 教练从事驾驶教学的年数 */
    @ExcelProperty("教学年限")
    private String teachingYears;

    /** 教练擅长的教学科目 */
    @ExcelProperty("擅长科目")
    private String goodSubject;

    /** 教练准教驾驶证类型（如C1、C2等） */
    @ExcelProperty("准教类型")
    private String driverLicenseName;

    /** 教练当前状态（如在职、休假、离职） */
    @ExcelProperty("教练状态")
    private String status;

    /** 教练的综合评分（学员评价平均分） */
    @ExcelProperty("教练评分")
    private Double score;

    /** 教练当前负责的学员总数 */
    @ExcelProperty("学生数量")
    private Long studentNum;
}
