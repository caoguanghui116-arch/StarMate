
package com.mashang.starmate.controller.manager;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.mashang.starmate.domain.entity.DrivingCoachTimeSchedule;
import com.mashang.starmate.domain.entity.DrivingInstructor;
import com.mashang.starmate.domain.param.manager.delete.DrivingCoachTimeScheduleDelete;
import com.mashang.starmate.domain.param.manager.query.DrivingCoachTimeScheduleCreate;
import com.mashang.starmate.domain.param.manager.query.DrivingCoachTimeScheduleCreateAndInstructQuery;
import com.mashang.starmate.domain.utils.CoachTimeGridUtil;
import com.mashang.starmate.domain.vo.manager.DrivingCoahTimeAndInstructorDtlVo;
import com.mashang.starmate.domain.vo.manager.ProfileInfoVO;
import com.mashang.starmate.domain.vo.manager.TimeGridVO;
import com.mashang.starmate.mapping.manager.DrivingCoachTimeScheduleMapping;
import com.mashang.starmate.service.manager.IDrivingCoachTimeScheduleService;
import com.mashang.starmate.service.manager.IDrivingInstructorService;
import com.mashang.starmate.service.manager.ISysUserService;
import com.mashang.starmate.controller.base.BaseController;
import com.mashang.starmate.common.vo.R;
import com.mashang.starmate.common.utils.SecurityUtils;
import com.mashang.starmate.common.utils.StringUtils;

import lombok.extern.slf4j.Slf4j;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 管理端--教练时间安排控制器
 * <p>
 * 负责教练端的个人中心和时间安排管理，包括：
 * 1. 管理员个人信息查询
 * 2. 教练可预约时段的批量新增和取消
 * 3. 根据时间安排查询教练信息
 * 4. 新版时间网格查询（按月份展示4:00-20:00时段可用性）
 * </p>
 *
 * @author StarMate
 */
@Validated
@Slf4j
@Tag(name = "管理端-个人中心")
@RestController
@RequestMapping("/drivingCoachTimeSchedule")
public class DrivingCoachTimeScheduleController extends BaseController {

    /** 年月参数正则：匹配"YYYY-MM"格式（如"2026-10"、"2026-1"） */
    private static final Pattern YEAR_MONTH = Pattern.compile("^(\\d{4})\\s*-\\s*(\\d{1,2})$");

    /** 日期时间格式化器 */
    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /** 时间网格Key格式化器（年月日时） */
    private static final DateTimeFormatter timeKeyFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH");

    /**
     * 教练时间安排服务（核心业务：批量新增/取消可预约时段、按月份查询时间安排）
     */
    @Autowired
    private IDrivingCoachTimeScheduleService drivingCoachTimeScheduleService;

    /**
     * 教练信息服务（教练信息查询）
     */
    @Autowired
    private IDrivingInstructorService drivingInstructorService;

    /**
     * 系统用户服务（管理员个人信息查询）
     */
    @Autowired
    private ISysUserService SysUserService;

    /**
     * 查询管理员个人信息详情
     * <p>
     * 接口路径: GET /drivingCoachTimeSchedule/selectUser
     * 返回值: R 包含管理员个人信息VO（来自SecurityUtils获取当前登录用户ID）
     * 业务逻辑: 通过当前登录用户ID查询系统用户信息
     * </p>
     */
    @GetMapping("selectUser")
    @Operation(summary = "查询管理员信息详情")
    @PreAuthorize("@myExpressionUtil.myAuthority('person:manager')")
    public R selectByUserId(){
        // 从安全上下文中获取当前登录用户ID
        Long userId = SecurityUtils.getUserId();
        ProfileInfoVO profileInfoVO = SysUserService.selectByuserId(userId);
        return profileInfoVO != null ? R.ok(profileInfoVO) : R.fail();
    }

    /**
     * 批量新增教练可预约时间安排
     * <p>
     * 接口路径: POST /drivingCoachTimeSchedule/batchAdd
     * 请求参数: scheduleList - 时间安排列表（含startTime和endTime）
     * 返回值: R 批量新增结果
     * 业务逻辑:
     *   1. 通过当前登录用户ID查询对应的教练信息
     *   2. 遍历每个时间段，校验是否已存在相同的时间安排（避免重复）
     *   3. 设置教练ID、用户ID、预约人数初始化为0、状态为1（可用）
     *   4. 批量保存到数据库
     * </p>
     */
    @PostMapping("/batchAdd")
    @Operation(summary = "批量新增教练时间安排")
    @PreAuthorize("@myExpressionUtil.myAuthority('person:manager')")
    public R batchAddSchedule(@RequestBody @Valid List<DrivingCoachTimeScheduleCreate> scheduleList) {
        // 获取当前登录用户ID
        Long userId = SecurityUtils.getUserId();
        // 查询当前用户对应的教练信息
        LambdaQueryWrapper<DrivingInstructor> lqw = new LambdaQueryWrapper<>();
        lqw.eq(DrivingInstructor::getUserId, userId);
        DrivingInstructor instructor = drivingInstructorService.getOne(lqw);
        Long instructorId = instructor.getInstructorId();

        // 遍历每个时间段，检查是否已存在（防重复）
        for (DrivingCoachTimeScheduleCreate drivingCoachTimeScheduleCreate : scheduleList) {
            LocalDateTime startTime = drivingCoachTimeScheduleCreate.getStartTime();
            LocalDateTime endTime = drivingCoachTimeScheduleCreate.getEndTime();
            LambdaQueryWrapper<DrivingCoachTimeSchedule> lambdaQueryWrapper =
                    new LambdaQueryWrapper<>();
            lambdaQueryWrapper.eq(DrivingCoachTimeSchedule::getStartTime, startTime);
            lambdaQueryWrapper.eq(DrivingCoachTimeSchedule::getEndTime, endTime);
            lambdaQueryWrapper.eq(DrivingCoachTimeSchedule::getUserId, userId);
            lambdaQueryWrapper.eq(DrivingCoachTimeSchedule::getDelFlag, 0);
            DrivingCoachTimeSchedule one = drivingCoachTimeScheduleService.getOne(lambdaQueryWrapper);
            if (one != null) {
                // 已存在该时间段安排，返回明确提示
                return R.fail("教练Id为：" + one.getInstructorId() + "的教练已设置"
                        + DATE_TIME_FORMATTER.format(one.getStartTime()) + "开始至"
                        + DATE_TIME_FORMATTER.format(one.getEndTime()) + "为可预约时段");
            }
        }

        // 转换为实体对象
        List<DrivingCoachTimeSchedule> create = DrivingCoachTimeScheduleMapping.INSTANCE.toCreate(scheduleList);
        for (DrivingCoachTimeSchedule drivingCoachTimeSchedule : create) {
            drivingCoachTimeSchedule.setInstructorId(String.valueOf(instructorId));
            drivingCoachTimeSchedule.setUserId(userId);
            drivingCoachTimeSchedule.setPerson("0");   // 初始预约人数为0
            drivingCoachTimeSchedule.setStatus("1");   // 状态设为可用
        }

        boolean success = drivingCoachTimeScheduleService.saveBatch(create);
        return success ? R.ok("批量新增成功") : R.fail("批量新增失败");
    }

    /**
     * 批量取消可预约时间安排
     * <p>
     * 接口路径: DELETE /drivingCoachTimeSchedule/delete
     * 请求参数: deleteList - 待取消的时间段列表（含startTime和endTime）
     * 返回值: R 批量取消结果
     * 业务逻辑:
     *   1. 校验删除列表非空
     *   2. 遍历每个时间段，确认数据库中确实存在该记录后执行删除
     *   3. 返回成功/失败结果
     * </p>
     */
    @DeleteMapping("/delete")
    @Operation(summary = "批量取消可预约时间安排")
    @PreAuthorize("@myExpressionUtil.myAuthority('person:manager')")
    public R deleteById(@RequestBody @Validated List<DrivingCoachTimeScheduleDelete> deleteList) {
        // 校验删除列表不为空
        if (deleteList == null || deleteList.isEmpty()) {
            return R.fail("待取消的时间安排列表不能为空");
        }

        // 遍历验证每个待删除时间段是否存在
        for (DrivingCoachTimeScheduleDelete delete : deleteList) {
            LambdaQueryWrapper<DrivingCoachTimeSchedule> lambdaQueryWrapper = new LambdaQueryWrapper<>();
            lambdaQueryWrapper.eq(DrivingCoachTimeSchedule::getStartTime, delete.getStartTime());
            lambdaQueryWrapper.eq(DrivingCoachTimeSchedule::getEndTime, delete.getEndTime());
            lambdaQueryWrapper.eq(DrivingCoachTimeSchedule::getUserId, SecurityUtils.getUserId());
            DrivingCoachTimeSchedule one = drivingCoachTimeScheduleService.getOne(lambdaQueryWrapper);
            if (one == null) {
                return R.fail("不存在该教练的时间安排");
            }
        }

        // 执行删除操作
        List<DrivingCoachTimeSchedule> delete = DrivingCoachTimeScheduleMapping.INSTANCE.toDelete(deleteList);
        int succeful = 0;
        for (DrivingCoachTimeSchedule drivingCoachTimeSchedule : delete) {
            drivingCoachTimeSchedule.setUserId(SecurityUtils.getUserId());
            LambdaQueryWrapper<DrivingCoachTimeSchedule> lambdaQueryWrapper = new LambdaQueryWrapper<>();
            lambdaQueryWrapper.eq(DrivingCoachTimeSchedule::getUserId, SecurityUtils.getUserId());
            lambdaQueryWrapper.eq(DrivingCoachTimeSchedule::getStartTime, drivingCoachTimeSchedule.getStartTime());
            lambdaQueryWrapper.eq(DrivingCoachTimeSchedule::getEndTime, drivingCoachTimeSchedule.getEndTime());
            boolean remove = drivingCoachTimeScheduleService.remove(lambdaQueryWrapper);
            if (remove) {
                succeful = succeful + 1;
            }
        }
        int size = delete.size();
        return succeful == size ? R.ok() : R.fail();
    }

    /**
     * 根据时间安排查询教练详细信息
     * <p>
     * 接口路径: GET /drivingCoachTimeSchedule/selectByUserId
     * 请求参数: coachTimeScheduleCreateAndInstructQuery - 包含startTime和endTime
     * 返回值: R 包含教练详情VO和当前段预约人数
     * 业务逻辑:
     *   1. 根据时间段和当前用户查询预约安排记录
     *   2. 获取当前预约人数（person字段）
     *   3. 查询教练详细信息并封装返回
     * </p>
     */
    @GetMapping("/selectByUserId")
    @Operation(summary = "根据安排表查询教练信息")
    @PreAuthorize("@myExpressionUtil.myAuthority('person:manager')")
    public R selectByUserId(@Validated DrivingCoachTimeScheduleCreateAndInstructQuery coachTimeScheduleCreateAndInstructQuery) {
        LocalDateTime startTime = coachTimeScheduleCreateAndInstructQuery.getStartTime();
        LocalDateTime endTime = coachTimeScheduleCreateAndInstructQuery.getEndTime();

        // 根据时间段和用户ID查询时间安排
        LambdaQueryWrapper<DrivingCoachTimeSchedule> lambdaQueryWrapper =
                new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(StringUtils.isNotEmpty(Collections.singleton
                        (coachTimeScheduleCreateAndInstructQuery.getStartTime())),
                DrivingCoachTimeSchedule::getStartTime, startTime);
        lambdaQueryWrapper.eq(StringUtils.isNotEmpty(Collections.singleton(coachTimeScheduleCreateAndInstructQuery.getEndTime())),
                DrivingCoachTimeSchedule::getEndTime, endTime);
        lambdaQueryWrapper.eq(DrivingCoachTimeSchedule::getUserId, SecurityUtils.getUserId());
        DrivingCoachTimeSchedule one = drivingCoachTimeScheduleService.getOne(lambdaQueryWrapper);

        // 获取当前时段的预约人数
        String person = null;
        if (one != null) {
            person = one.getPerson();
        }

        // 查询教练信息
        LambdaQueryWrapper<DrivingInstructor> lqw = new LambdaQueryWrapper<>();
        lqw.eq(DrivingInstructor::getUserId, SecurityUtils.getUserId());
        DrivingInstructor drivingInstructor = drivingInstructorService.getOne(lqw);
        DrivingCoahTimeAndInstructorDtlVo DtlVo = DrivingCoachTimeScheduleMapping.INSTANCE.dtlVo(drivingInstructor);
        DtlVo.setPerson(person);
        return R.ok(DtlVo);
    }

    /**
     * 新版查询教练时间安排（时间网格视图）
     * <p>
     * 接口路径: GET /drivingCoachTimeSchedule/month
     * 请求参数: yearAndMonth - 年月格式字符串（如"2026-10"、"2026-1"）
     * 返回值: R 包含时间网格VO列表（每天4:00-20:00各小时段的可用状态）
     * 业务逻辑:
     *   1. 校验年月参数格式和范围
     *   2. 生成当月4:00-20:00空白时间网格模板
     *   3. 查询数据库中该月的教练时间安排数据
     *   4. 将实际数据填充到模板中，标识已安排时段的状态和预约人数
     * </p>
     */
    @Operation(summary = "新版查询时间安排")
    @GetMapping("/month")
    @PreAuthorize("@myExpressionUtil.myAuthority('person:manager')")
    public R<List<TimeGridVO>> getCoachMonthTimeGrid(
            @RequestParam @Parameter(description = "标准年月格式，2026-10）",
                    required = true) String yearAndMonth) {
        // 1. 非空校验：先拦截空参
        if (!StringUtils.hasText(yearAndMonth)) {
            return R.fail(400, "年月参数不能为空，请传入如2026-1或2026-01的格式");
        }

        // 2. 正则匹配：必须先判断matches()为true，才能取分组
        Matcher matcher = YEAR_MONTH.matcher(yearAndMonth.trim());
        if (!matcher.matches()) {
            return R.fail(400, "年月格式错误，请传入如2026-1或2026-01的格式");
        }

        int year, month;
        try {
            year = Integer.parseInt(matcher.group(1));  // 提取年份
            month = Integer.parseInt(matcher.group(2)); // 提取月份
        } catch (NumberFormatException e) {
            return R.fail(400, "年份/月份必须为有效数字，请检查输入格式");
        }

        // 4. 年、月范围合法性校验
        if (year < 1970 || year > 2100) {
            return R.fail(400, "年份范围需在1970-2100之间，请调整后重试");
        }
        if (month < 1 || month > 12) {
            return R.fail(400, "月份需在1-12之间，请检查输入");
        }

        // 1. 生成4-20点空白时间网格模板
        List<TimeGridVO> template = CoachTimeGridUtil.generateCoachTemplate(year, month);

        // 2. 查数据库中的教练时间安排数据
        List<DrivingCoachTimeSchedule> scheduleList = drivingCoachTimeScheduleService.selectCoachTimeByYearAndMonth(year, month);

        // 3. 将实际数据填充到模板中
        for (TimeGridVO timeGridVO : template) {
            for (DrivingCoachTimeSchedule drivingCoachTimeSchedule : scheduleList) {
                LocalDateTime startTime = drivingCoachTimeSchedule.getStartTime();
                String timeKey = timeGridVO.getTimeKey();
                String format = startTime.format(timeKeyFormatter);
                // key匹配则标识该时段已安排
                if (timeKey.equals(format)) {
                    timeGridVO.setStatus(1);  // 状态设为已安排
                    timeGridVO.setPerson(drivingCoachTimeSchedule.getPerson()); // 记录当前预约人数
                }
            }
        }

        return R.ok(template);
    }

}
