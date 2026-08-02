
package com.mashang.starmate.controller.student;

import com.mashang.starmate.domain.vo.student.StudentDataOverviewDtlVo;
import com.mashang.starmate.domain.vo.student.StudentDataOverviewNoticeDtlVo;
import com.mashang.starmate.service.manager.INoticeService;
import com.mashang.starmate.service.student.IStudentService;
import com.mashang.starmate.controller.base.BaseController;
import com.mashang.starmate.common.vo.R;
import com.mashang.starmate.common.utils.SecurityUtils;

import lombok.extern.slf4j.Slf4j;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 学员端首页控制器
 * <p>
 * 负责学员端首页的数据概览展示，提供学员个人的学习数据和系统公告的一站式视图。
 * 功能包括：
 * 1. 学员个人学习数据概览（学习进度、课程统计等）
 * 2. 系统通知公告列表展示
 * 3. 用户身份校验（确保当前登录用户确认为学员角色）
 * </p>
 *
 * @author StarMate
 */
@Slf4j
@Tag(name = "首页")
@RestController
@RequestMapping("/home")
public class
StudentHomePageController extends BaseController {

    /**
     * 通知公告服务（查询面向学员的系统公告）
     */
    @Autowired
    private INoticeService noticeService;

    /**
     * 学员服务（学员数据概览统计、学员身份校验）
     */
    @Autowired
    private IStudentService studentService;

    /**
     * 学员端首页数据概览
     * <p>
     * 接口路径: GET /home/student/overview
     * 返回值: R 包含学员数据概览VO，包括：
     *   - 学员个人学习进度统计
     *   - 学员课程完成情况
     *   - 系统通知公告列表
     * 业务逻辑:
     *   1. 通过SecurityUtils获取当前登录用户ID
     *   2. 校验当前用户是否为学员（通过userId查studentId）
     *   3. 查询学员个人的学习数据概览
     *   4. 查询面向学员的系统公告列表
     *   5. 封装为统一的数据概览VO返回
     * </p>
     */
    @Operation(summary = "学员端----数据概览")
    @GetMapping("/student/overview")
    @PreAuthorize("@myExpressionUtil.myAuthority('data:manager')")
    public R studentDataOverview() {
        // 获取当前登录用户ID
        Long userId = SecurityUtils.getUserId();
        // 校验当前用户是否为学员身份
        Long studentIdByUserId = studentService.getStudentIdByUserId(userId);
        if (studentIdByUserId == null) {
            return R.fail("当前用户不是学员，无法查看学员数据");
        }

        // 查询面向学员的通知公告
        List<StudentDataOverviewNoticeDtlVo> studentDataOverviewNoticeDtlVos = noticeService.allDataOverviewNotice(studentIdByUserId);

        // 查询学员个人学习数据概览
        StudentDataOverviewDtlVo student = studentService.student(studentIdByUserId);
        student.setDataOverviewNoticeDtlVoS(studentDataOverviewNoticeDtlVos);

        if (student != null) {
            return R.ok(student);
        }
        return R.fail("查询失败");
    }

}
