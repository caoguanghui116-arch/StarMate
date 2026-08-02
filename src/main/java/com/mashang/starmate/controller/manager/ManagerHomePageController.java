
package com.mashang.starmate.controller.manager;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.mashang.starmate.domain.entity.DrivingNotice;
import com.mashang.starmate.domain.vo.manager.DataOverviewNoticeDtlVo;
import com.mashang.starmate.domain.vo.manager.ManagerDataOverviewDtlVo;
import com.mashang.starmate.mapping.manager.NoticeMapping;
import com.mashang.starmate.service.manager.IAppointmentService;
import com.mashang.starmate.service.manager.IBillRecordService;
import com.mashang.starmate.service.manager.INoticeService;
import com.mashang.starmate.service.student.IStudentService;
import com.mashang.starmate.common.constant.NoticeConstants;
import com.mashang.starmate.controller.base.BaseController;
import com.mashang.starmate.common.vo.R;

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
 * 管理端首页控制器
 * <p>
 * 负责驾校管理后台首页的数据概览展示，提供一站式运营数据视图，包括：
 * 1. 学员总数统计与环比数据
 * 2. 活跃学员（当月/上月学习中的学员）统计
 * 3. 总收入（当月/上月）统计
 * 4. 待处理预约数量（当日/昨日）统计
 * 5. 系统通知公告列表展示
 * </p>
 *
 * @author StarMate
 */
@Slf4j
@Tag(name = "首页")
@RestController
@RequestMapping("/home")
public class ManagerHomePageController extends BaseController {

    /**
     * 通知公告服务（查询系统公告列表）
     */
    @Autowired
    private INoticeService noticeService;

    /**
     * 学员服务（学员总数、活跃学员统计）
     */
    @Autowired
    private IStudentService studentService;

    /**
     * 账单记录服务（收入统计）
     */
    @Autowired
    private IBillRecordService billRecordService;

    /**
     * 预约服务（预约状态统计）
     */
    @Autowired
    private IAppointmentService appointmentService;

    /**
     * 管理端首页数据概览
     * <p>
     * 接口路径: GET /home/manager/overview
     * 返回值: R 包含管理端数据概览VO，包括：
     *   - 学员总人数（studentNumber）
     *   - 当月活跃学员数（learnStudent）
     *   - 当月总收入（totalRevenue）
     *   - 当日待处理预约数（pendingAppointments）
     *   - 上月数据对比（上月学员数、上月活跃学员、上月收入、昨日待处理预约）
     *   - 通知公告列表（dataOverviewNoticeDtlVoS）
     * 业务逻辑:
     *   1. 聚合studentService、billRecordService、appointmentService的统计数据
     *   2. 查询状态正常的系统公告列表
     *   3. 封装为统一的数据概览VO返回
     * </p>
     */
    @Operation(summary = "管理端----数据概览")
    @GetMapping("/manager/overview")
    @PreAuthorize("@myExpressionUtil.myAuthority('data:manager')")
    public R<ManagerDataOverviewDtlVo> managerDataOverview(){
        // 当前的学员总人数
        int allCount = (int) studentService.count();
        // 上月新增学员数
        int lastMonthStudentMount = studentService.lastMonthStudentMount();
        // 上月活跃学员数
        int countLastMonthActiveStudent = studentService.countLastMonthActiveStudent();
        // 当月活跃学员数
        int countOnMonthActiveStudent = studentService.countOnMonthActiveStudent();
        // 上月总收入
        double lastMonthTotalIncome = billRecordService.getLastMonthTotalIncome();
        // 当月总收入
        double onMonthTotalIncome = billRecordService.selectOnMonthTotalIncome();
        // 昨日待处理预约数（status=1）
        int countYesterdayStatusOne = appointmentService.countYesterdayStatusOne();
        // 当日待处理预约数（status=1）
        int countOnDayStatusOne = appointmentService.countOnDayStatusOne();

        // 查询状态正常的通知公告
        LambdaQueryWrapper<DrivingNotice> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(DrivingNotice::getStatus, NoticeConstants.NORMAL_STATUS);
        List<DrivingNotice> noticeList = noticeService.list(wrapper);
        List<DataOverviewNoticeDtlVo> dataOverviewNoticeDtlVo =
                NoticeMapping.INSTANCE.toDataOverviewNoticeDtlVo(noticeList);

        // 封装数据概览VO
        ManagerDataOverviewDtlVo managerDataOverviewDtlVo = new ManagerDataOverviewDtlVo();
        managerDataOverviewDtlVo.setStudentNumber(allCount);
        managerDataOverviewDtlVo.setLearnStudent(countOnMonthActiveStudent);
        managerDataOverviewDtlVo.setTotalRevenue(onMonthTotalIncome);
        managerDataOverviewDtlVo.setPendingAppointments(countOnDayStatusOne);
        // 上月对比数据
        managerDataOverviewDtlVo.setLastMonthStudentNumber(lastMonthStudentMount);
        managerDataOverviewDtlVo.setLastMonthLearnStudent(countLastMonthActiveStudent);
        managerDataOverviewDtlVo.setLastMonthTotalRevenue(lastMonthTotalIncome);
        managerDataOverviewDtlVo.setLastDayPendingAppointments(countYesterdayStatusOne);
        // 通知公告
        managerDataOverviewDtlVo.setDataOverviewNoticeDtlVoS(dataOverviewNoticeDtlVo);

        return R.ok(managerDataOverviewDtlVo);
    }

}
