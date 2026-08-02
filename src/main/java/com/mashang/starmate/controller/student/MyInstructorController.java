
package com.mashang.starmate.controller.student;

import com.mashang.starmate.domain.vo.student.MyInstructorVo;
import com.mashang.starmate.service.student.IMyInstructorService;
import com.mashang.starmate.controller.base.BaseController;
import com.mashang.starmate.common.vo.R;

import lombok.extern.slf4j.Slf4j;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * 学员端--我的教练控制器
 * <p>
 * 负责学员查看自己所属教练的信息和排班安排，功能包括：
 * 1. 查询学员的专属教练基本信息
 * 2. 查询教练的时段安排表（排班矩阵），用于学员选择可预约时间
 * </p>
 *
 * @author StarMate
 */
@Slf4j
@RestController
@RequestMapping("/myInstructor")
@Tag(name = "学员端--我的教练")
public class MyInstructorController extends BaseController {

    /**
     * 我的教练服务（教练信息和排班查询）
     */
    @Autowired
    private IMyInstructorService myInstructorService;

    /**
     * 查询学员的专属教练基本信息
     * <p>
     * 接口路径: GET /myInstructor
     * 请求参数: studentId - 学员ID
     * 返回值: R 包含教练基本信息VO（姓名、联系方式、评分等）
     * 业务逻辑: 通过学员ID查找其分配的教练
     * </p>
     */
    @GetMapping
    @Operation(summary = "查询我的教练")
    @PreAuthorize("@myExpressionUtil.myAuthority('instructor:manager')")
    public R getMyInstructor(Long studentId) {
        MyInstructorVo myInstructorVo = myInstructorService.selectMyInstructorById(studentId);
        if (myInstructorVo == null) {
            return R.fail("该学员没有相对应的教练");
        }
        return R.ok(myInstructorVo);
    }

    /**
     * 查询教练时段安排表（排班矩阵）
     * <p>
     * 接口路径: GET /myInstructor/matrix/with-week
     * 请求参数: studentId - 学员ID（通过学员->教练关联关系查询排班）
     * 返回值: Map 包含三个字段：
     *   - scheduleMatrix: int[][] 7x19的二维排班矩阵（行=星期，列=时段，值表示可用/不可用）
     *   - weekDays: String[] 星期中文名称数组
     *   - timeSlots: String[] 19个时间段标签（4:00-23:00每小时一段）
     * 业务逻辑: 通过学员ID找到其教练，查询教练的排班矩阵，供前端可视化展示和时段选择
     * </p>
     */
    @Operation(summary = "查询时段安排表")
    @GetMapping("/matrix/with-week")
    @PreAuthorize("@myExpressionUtil.myAuthority('instructor:manager')")
    public Map<String, Object> getScheduleMatrixWithWeek(@RequestParam("studentId") Long studentId) {
        // 通过学员ID查询其教练的排班矩阵
        int[][] matrix = myInstructorService.createScheduleMatrixFromDB(studentId);
        Map<String, Object> result = new HashMap<>();
        result.put("scheduleMatrix", matrix);
        result.put("weekDays", new String[]{"周一", "周二", "周三", "周四", "周五", "周六", "周日"});
        result.put("timeSlots", new String[]{
                "04:00-05:00", "05:00-06:00", "06:00-07:00", "07:00-08:00",
                "08:00-09:00", "09:00-10:00", "10:00-11:00", "11:00-12:00",
                "12:00-13:00", "13:00-14:00", "14:00-15:00", "15:00-16:00",
                "16:00-17:00", "17:00-18:00", "18:00-19:00", "19:00-20:00",
                "20:00-21:00", "21:00-22:00", "22:00-23:00"
        });
        return result;
    }

}
