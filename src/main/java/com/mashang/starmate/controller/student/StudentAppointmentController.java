
package com.mashang.starmate.controller.student;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.mashang.starmate.domain.entity.DrivingInstructor;
import com.mashang.starmate.domain.param.manager.create.CreateStudentAppointment;
import com.mashang.starmate.domain.vo.manager.ReservationSlot;
import com.mashang.starmate.domain.vo.student.AllInstructorListVo;
import com.mashang.starmate.domain.vo.student.StudentAppointmentVo;
import com.mashang.starmate.domain.vo.student.TimeSlotVO;
import com.mashang.starmate.mapping.manager.InstructorMapping;
import com.mashang.starmate.service.manager.IAppointmentService;
import com.mashang.starmate.service.manager.IInstructorService;
import com.mashang.starmate.service.student.IStudentService;
import com.mashang.starmate.common.constant.InstructorConstants;
import com.mashang.starmate.controller.base.BaseController;
import com.mashang.starmate.common.vo.R;

import lombok.extern.slf4j.Slf4j;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

/**
 * 学员端--预约管理控制器
 * <p>
 * 负责学员端的预约功能，是学员与教练建立学习关系的前端入口。
 * 功能包括：
 * 1. 创建预约（选择教练、时间、科目等）
 * 2. 查询所有教练列表（供学员选择教练）
 * 3. 查询学员自己的科目二/科目三教练
 * 4. 查询在职教练的预约时间安排
 * 5. AI智能推荐低峰时段（帮助学员找到人少的时段）
 * 6. AI教练推荐（根据选中时段推荐合适教练）
 * </p>
 *
 * @author StarMate
 */
@Slf4j
@Tag(name = "学员端--预约")
@RestController
@RequestMapping("/student")
public class StudentAppointmentController extends BaseController {

    /**
     * 教练服务（教练列表查询、在职教练时间查询）
     */
    @Autowired
    private IInstructorService instructorService;

    /**
     * 预约服务（创建预约、AI推荐等核心业务）
     */
    @Autowired
    private IAppointmentService appointmentService;

    /**
     * 学员服务（学员信息查询）
     */
    @Autowired
    private IStudentService studentService;

    /**
     * 创建预约
     * <p>
     * 接口路径: POST /student/create/instructor
     * 请求参数: createStudentAppointment - 预约创建参数（教练ID、预约日期时间、科目等）
     * 返回值: R 包含预约结果VO
     * </p>
     */
    @Operation(summary = "添加预约")
    @PostMapping("/create/instructor")
    @PreAuthorize("@myExpressionUtil.myAuthority('appointment:manager')")
    public R<StudentAppointmentVo> createStudentAppointment(@RequestBody @Validated CreateStudentAppointment createStudentAppointment){
        return R.ok(appointmentService.createAppointment(createStudentAppointment));
    }

    /**
     * 查询所有在职教练列表
     * <p>
     * 接口路径: GET /student/all/instructor
     * 返回值: R 包含所有教练列表
     * </p>
     */
    @Operation(summary = "查询所有教练")
    @GetMapping("/all/instructor")
    @PreAuthorize("@myExpressionUtil.myAuthority('appointment:manager')")
    public R allInstructor(){
        List<AllInstructorListVo> allInstructorListVos = instructorService.allnstructorList();
        return R.ok(allInstructorListVos);
    }

    /**
     * 查询学员的科目二教练
     * <p>
     * 接口路径: GET /student/my/instructor/two
     * 返回值: R 包含学员科目二的教练信息
     * </p>
     */
    @Operation(summary = "我的教练---(科目二)")
    @GetMapping("/my/instructor/two")
    @PreAuthorize("@myExpressionUtil.myAuthority('appointment:manager')")
    public R myInstructorTwo(){
        return R.ok(instructorService.myInstructor());
    }

    /**
     * 查询学员的科目三教练
     * <p>
     * 接口路径: GET /student/my/instructor/three
     * 返回值: R 包含学员科目三的教练信息
     * </p>
     */
    @Operation(summary = "我的教练---(科目三)")
    @GetMapping("/my/instructor/three")
    @PreAuthorize("@myExpressionUtil.myAuthority('appointment:manager')")
    public R myInstructorThree(){
        return R.ok(instructorService.myThreeInstructor());
    }

    /**
     * 查询指定在职教练的预约时间安排
     * <p>
     * 接口路径: GET /student/instructor/time/{instructorId}
     * 路径参数: instructorId - 教练ID
     * 返回值: R 包含教练可预约时段信息（ReservationSlot）
     * 业务逻辑: 只查询状态为"在职"的教练（过滤离职/休假教练）
     * </p>
     */
    @Operation(summary = "在职教练预约时间安排")
    @GetMapping("/instructor/time/{instructorId}")
    @Parameter(name = "instructorId", description = "教练id")
    @PreAuthorize("@myExpressionUtil.myAuthority('appointment:manager')")
    public R<ReservationSlot> reservationSlot(@PathVariable Long instructorId){
        // 查询在职状态的教练
        LambdaQueryWrapper<DrivingInstructor> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(DrivingInstructor::getStatus, InstructorConstants.ON_STATUS);
        wrapper.eq(DrivingInstructor::getInstructorId, instructorId);
        DrivingInstructor instructor = instructorService.getOne(wrapper);
        ReservationSlot slot = InstructorMapping.INSTANCE.toSlot(instructor);
        slot.setInstructorId(instructorId);
        return R.ok(slot);
    }

    /**
     * AI智能生成低峰时段推荐
     * <p>
     * 接口路径: GET /student/ai/low/peak/time
     * 请求参数: date - 预约日期（格式yyyy-MM-dd）
     * 返回值: R 包含低峰时段列表，帮助学员避开拥挤时段
     * 业务逻辑:
     *   1. 前端传日期 -> 查询该日期的历史预约数据
     *   2. 后端整理成AI可理解的JSON格式
     *   3. AI分析哪些时段预约少（低峰）
     *   4. AI只返回低峰时间段JSON
     *   5. 后端解析 -> 返回给前端
     * </p>
     *
     * @param date 预约日期
     * @return AI推荐的低峰时段列表
     */
    @Operation(summary = "ai智能生成低峰时段")
    @GetMapping("/ai/low/peak/time")
    @PreAuthorize("@myExpressionUtil.myAuthority('appointment:manager')")
    @Parameter(name = "Date", description = "预约日期", example = "yyyy-MM-dd")
    public R lowPeakTimeSlots(
            @RequestParam
            @DateTimeFormat(pattern = "yyyy-MM-dd")
            Date date
    ) {
        return R.ok(appointmentService.aiRecommendLowPeakTimeSlots(date));
    }

    /**
     * AI教练推荐：根据选中的时间段推荐最合适的教练
     * <p>
     * 接口路径: POST /student/ai/instructor
     * 请求参数: timeSlot - 学员选中的时间段列表
     * 返回值: R 包含推荐教练列表（AI综合考虑教练评分、空闲度、经验等因素）
     * 业务逻辑: 根据学员选择的空闲时间，AI智能匹配最适合的教练
     * </p>
     */
    @Operation(summary = "ai教练推荐")
    @PostMapping("/ai/instructor")
    @PreAuthorize("@myExpressionUtil.myAuthority('appointment:manager')")
    public R recommendInstructor(@RequestBody List<TimeSlotVO> timeSlot) {
        return R.ok(
                appointmentService.recommendInstructor(timeSlot)
        );
    }

}
