package com.mashang.starmate.domain.vo.export;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import lombok.Data;

/**
 * 学员信息导出VO
 * <p>
 * 用于管理端导出学员信息数据到Excel文件。
 * 对应接口：管理端-学员管理-导出学员列表。
 * </p>
 *
 * @author StarMate
 */
@Data
public class StudentExportVo {

    /** 学员的唯一标识ID */
    @ExcelProperty("学员ID")
    private Long studentId;

    /** 学员的真实姓名 */
    @ExcelProperty("学员姓名")
    private String studentName;

    /** 学员的手机号码 */
    @ExcelProperty("手机号码")
    private String phone;

    /** 学员的紧急联系人电话 */
    @ExcelProperty("紧急联系人")
    private String emergencyPhone;

    /** 学员的身份证号码 */
    @ExcelProperty("身份证号")
    private String idNumber;

    /** 学员报考的驾驶证类型名称（如C1、C2） */
    @ExcelProperty("驾驶证类型")
    private String driverLicenseName;

    /** 学员当前状态（如在学、毕业、休学） */
    @ExcelProperty("学员状态")
    private String status;

    /** 学员当前所处科目的名称 */
    @ExcelProperty("当前科目")
    private String subjectName;

    /** 学员已完成的学时数 */
    @ExcelProperty("已完成学时")
    private String finishedHours;

    /** 学员的学习进度状态 */
    @ExcelProperty("学习状态")
    private String studyStatus;

    /** 学员分配的教练姓名 */
    @ExcelProperty("教练姓名")
    private String instructorName;

    /** 教练的联系电话 */
    @ExcelProperty("教练电话")
    private String instructorPhone;

    /** 教练的综合评分 */
    @ExcelProperty("教练评分")
    private Double score;

    /** 学员信息创建时间，格式yyyy-MM-dd HH:mm:ss */
    @ExcelProperty("创建时间")
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    private java.util.Date createTime;
}
