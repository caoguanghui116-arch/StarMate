package com.mashang.starmate.domain.vo.export;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * 课程信息导出VO
 *
 * @author StarMate
 */
@Data
public class CourseExportVo {

    @ExcelProperty("课程ID")
    private Long courseId;

    @ExcelProperty("课程名称")
    private String courseName;

    @ExcelProperty("总课时")
    private String allHours;

    @ExcelProperty("课程状态")
    private String status;

    @ExcelProperty("课程类型")
    private String type;
}
