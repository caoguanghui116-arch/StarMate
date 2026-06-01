package com.mashang.starmate.domain.vo.export;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * 课程信息导出VO
 * <p>
 * 用于管理端导出课程数据到Excel文件。
 * 对应接口：管理端-课程管理-导出课程列表。
 * </p>
 *
 * @author StarMate
 */
@Data
public class CourseExportVo {

    /** 课程的唯一标识ID */
    @ExcelProperty("课程ID")
    private Long courseId;

    /** 课程名称（如C1普通班、C2 VIP班等） */
    @ExcelProperty("课程名称")
    private String courseName;

    /** 课程的总课时数 */
    @ExcelProperty("总课时")
    private String allHours;

    /** 课程状态（如上架、下架） */
    @ExcelProperty("课程状态")
    private String status;

    /** 课程类型（如普通班、VIP班、周末班等） */
    @ExcelProperty("课程类型")
    private String type;
}
