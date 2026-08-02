
package com.mashang.starmate.controller.manager;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import com.mashang.starmate.common.utils.EasyExcelUtils;

import com.mashang.starmate.domain.param.manager.query.ManagerAppointmentQuery;

import com.mashang.starmate.domain.vo.export.AppointmentExportVo;

import com.mashang.starmate.domain.vo.manager.ManagerAppointmentListVo;

import com.mashang.starmate.domain.vo.student.AllInstructorListVo;

import com.mashang.starmate.domain.vo.student.AllSubjectVo;

import com.mashang.starmate.service.impl.student.AppointmentPeakVO;

import com.mashang.starmate.service.manager.IAppointmentService;

import com.mashang.starmate.service.manager.IInstructorService;

import com.mashang.starmate.service.student.ISubjectService;

import com.mashang.starmate.controller.base.BaseController;

import com.mashang.starmate.common.vo.R;

import com.mashang.starmate.common.page.PageQuery;

import com.mashang.starmate.common.page.TableDataInfo;

import com.mashang.starmate.common.enums.BusinessType;

import com.mashang.starmate.common.annotation.Log;

//import io.swagger.annotations.Api;
//
//import io.swagger.v3.oas.annotations.Parameter;
//
//import io.swagger.annotations.ApiOperation;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.BeanUtils;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;

import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletResponse;

import java.util.ArrayList;

import java.util.List;

/**
 * 管理端--预约管理控制器
 * <p>
 * 负责驾校管理后台的预约相关业务，包括：
 * 1. 预约状态统计（待审核、已确认、已完成、已取消）
 * 2. 预约列表分页查询与导出Excel
 * 3. 预约详情查看、审批通过/拒绝
 * 4. 预约高峰分析（本周、下周AI预测）
 * 5. AI智能分析推荐
 * 6. 科目和教练下拉数据查询
 * </p>
 *
 * @author StarMate
 */
@Slf4j
@Tag(name = "管理端--预约管理")
@RestController
@RequestMapping("/home")
public class AppointmentManagerController extends BaseController {

    /**
     * 预约服务（核心业务逻辑：预约CRUD、状态统计、高峰分析、AI分析）
     */
    @Autowired
    private IAppointmentService appointmentService;

    /**
     * 教练服务（提供教练列表查询）
     */
    @Autowired
    private IInstructorService instructorService;

    /**
     * 科目服务（提供科目列表查询）
     */
    @Autowired
    private ISubjectService subjectService;

    /**
     * 查询待审核预约条数
     * <p>
     * 接口路径: GET /home/awaiting/approval
     * 返回值: 待审核状态的预约总数量
     * 业务场景: 管理端首页展示待处理预约数量
     * </p>
     */
    @Operation(summary = "待审核预约条数")
    @GetMapping("/awaiting/approval")
    @PreAuthorize("@myExpressionUtil.myAuthority('appointment:manager')")
    public R awaitingApproval(){
        return R.ok(appointmentService.awaitingApproval());
    }

    /**
     * 查询已确认预约条数
     * <p>
     * 接口路径: GET /home/confirm/approval
     * 返回值: 已确认（审批通过）状态的预约总数量
     * </p>
     */
    @Operation(summary = "已确认预约条数")
    @GetMapping("/confirm/approval")
    @PreAuthorize("@myExpressionUtil.myAuthority('appointment:manager')")
    public R confirmApproval(){
        return R.ok(appointmentService.confirmApproval());
    }

    /**
     * 查询今日已完成的预约条数
     * <p>
     * 接口路径: GET /home/completed/approval
     * 返回值: 今日完成状态的预约数量
     * 业务逻辑: 根据预约日期和完成状态过滤统计
     * </p>
     */
    @Operation(summary = "今日完成预约条数")
    @GetMapping("/completed/approval")
    @PreAuthorize("@myExpressionUtil.myAuthority('appointment:manager')")
    public R completedTodayApproval(){
        return R.ok(appointmentService.completedTodayApproval());
    }

    /**
     * 查询已取消预约条数
     * <p>
     * 接口路径: GET /home/cancel/approval
     * 返回值: 已取消状态的预约总数量
     * </p>
     */
    @Operation(summary = "已取消预约条数")
    @GetMapping("/cancel/approval")
    @PreAuthorize("@myExpressionUtil.myAuthority('appointment:manager')")
    public R cancelApproval(){
        int i = appointmentService.completedTodayApproval();
        System.out.println(i);
        return R.ok(appointmentService.cancelApproval());
    }

    /**
     * 分页查询预约列表（支持多条件模糊搜索）
     * <p>
     * 接口路径: GET /home/all/approval
     * 请求参数:
     *   - pageQuery: 分页参数（pageNum, pageSize）
     *   - managerAppointmentQuery: 查询条件（预约状态、学员姓名、手机号、教练名称、科目名称）
     * 返回值: TableDataInfo 分页数据，包含rows和total
     * 业务逻辑: 支持按预约状态、学员姓名/手机号模糊搜索，以及按教练名称和科目名称筛选
     * </p>
     *
     * TableDataInfo<List<ManagerAppointmentListVo>> 改为 TableDataInfo<ManagerAppointmentListVo>
     *     rows 本身就是 List<T>
     *     泛型 T 只作用在 rows 上
     */
    @Operation(summary = "预约列表",description = "可以根据预约状态、学员姓名、手机号进行那个模糊以及根据教练名称和科目名称进行查询")
    @GetMapping("all/approval")
    @PreAuthorize("@myExpressionUtil.myAuthority('appointment:manager')")
    public TableDataInfo<ManagerAppointmentListVo> allApproval(@Validated PageQuery pageQuery, ManagerAppointmentQuery managerAppointmentQuery){
        // 调用Service层分页查询
        Page<ManagerAppointmentListVo> page =
                appointmentService.page(pageQuery, managerAppointmentQuery);
        TableDataInfo<ManagerAppointmentListVo> rspData = new TableDataInfo<>();
        rspData.setRows(page.getRecords());
        rspData.setTotal(page.getTotal());
        rspData.setCode(200);
        return rspData;
    }

    /**
     * 查询本周预约高峰统计结果
     * <p>
     * 接口路径: GET /home/weeklyPeak
     * 返回值: 预约高峰分析列表
     * 业务逻辑: count >= 10 表示高峰，5 <= count < 10 表示中峰，count < 5 表示低峰
     * </p>
     */
    @Operation(summary = "本周预约高峰统计结果",description = "count ≥ 10  → 高峰" + "5 ≤ count < 10 → 中峰" + "count < 5 → 低峰")
    @GetMapping("/weeklyPeak")
    @PreAuthorize("@myExpressionUtil.myAuthority('appointment:manager')")
    public R weeklyPeak() {
        List<AppointmentPeakVO> peaks =
                appointmentService.getWeeklyAppointmentPeaks();
        return R.ok(peaks);
    }

    /**
     * 查询所有科目（供前端下拉选择使用）
     * <p>
     * 接口路径: GET /home/subject
     * 返回值: 所有科目列表（科目ID、科目名称等）
     * </p>
     */
    @Operation(summary = "查询所有科目")
    @GetMapping("/subject")
    @PreAuthorize("@myExpressionUtil.myAuthority('appointment:manager')")
    public R<List<AllSubjectVo>> allSubject(){
        return R.ok(subjectService.allSubject());
    }

    /**
     * 查询所有教练（供前端下拉选择使用）
     * <p>
     * 接口路径: GET /home/instructor
     * 返回值: 所有教练列表（教练ID、姓名、联系方式等）
     * </p>
     */
    @Operation(summary = "查询所有教练")
    @GetMapping("/instructor")
    @PreAuthorize("@myExpressionUtil.myAuthority('appointment:manager')")
    public R allInstructor(){
        List<AllInstructorListVo> allInstructorListVos = instructorService.allnstructorList();
        return R.ok(allInstructorListVos);
    }

    /**
     * 查询预约详情
     * <p>
     * 接口路径: GET /home/appointment/dtl/{appointmentId}
     * 路径参数: appointmentId - 预约ID
     * 返回值: 预约详情VO（包含学员信息、教练信息、预约时间、状态等）
     * </p>
     */
    @Operation(summary = "预约详情")
    @GetMapping("/appointment/dtl/{appointmentId}")
    @PreAuthorize("@myExpressionUtil.myAuthority('appointment:manager')")
    @Parameter(name = "appointmentId", description = "预约id")
    public R<ManagerAppointmentListVo> appointmentDtl(@PathVariable Long appointmentId){
        return R.ok(appointmentService.appointmentDtl(appointmentId));
    }

    /**
     * 审批通过预约
     * <p>
     * 接口路径: PUT /home/update/status/{appointmentId}
     * 路径参数: appointmentId - 要审批的预约ID
     * 业务逻辑: 将指定预约的状态更新为"已确认"
     * </p>
     */
    @Operation(summary = "通过预约")
    @PutMapping("/update/status/{appointmentId}")
    @Parameter(name = "appointmentId", description = "预约id")
    @PreAuthorize("@myExpressionUtil.myAuthority('appointment:manager')")
    public R updateStatus(@PathVariable Long appointmentId) {
        return toR(appointmentService.updateStatus(appointmentId));
    }

    /**
     * 拒绝（删除）预约
     * <p>
     * 接口路径: DELETE /home/delete/{appointmentId}
     * 路径参数: appointmentId - 要拒绝的预约ID
     * 业务逻辑: 管理员拒绝预约，将预约标记为取消状态
     * </p>
     */
    @Operation(summary = "拒绝预约")
    @DeleteMapping("delete/{appointmentId}")
    @Parameter(name = "appointmentId", description = "预约id")
    @PreAuthorize("@myExpressionUtil.myAuthority('appointment:manager')")
    public R deleteCourse(@PathVariable Long appointmentId) {
        return toR(appointmentService.managerDeleteAppointment(appointmentId));
    }

    /**
     * AI预测下周预约高峰情况
     * <p>
     * 接口路径: POST /home/chat/appointment
     * 返回值: 下周每天的预约高峰预测数据
     * 业务逻辑: 基于历史预约数据，使用AI算法预测下周高峰时段
     *           count >= 10 表示高峰，5 <= count < 10 表示中峰，count < 5 表示低峰
     * </p>
     */
    @Operation(summary = "Ai下周预测",description = "count ≥ 10  → 高峰" + "5 ≤ count < 10 → 中峰" + "count < 5 → 低峰")
    @PostMapping("/chat/appointment")
    @PreAuthorize("@myExpressionUtil.myAuthority('appointment:manager')")
    public R chatAppointment() {
        return R.ok(appointmentService.getNextWeeklyAppointmentPeaks());
    }

    /**
     * AI智能分析预约数据
     * <p>
     * 接口路径: POST /home/smart/analysis
     * 返回值: AI分析结果，包含预约趋势、建议等
     * 业务逻辑: 调用AI模型对预约数据进行综合分析
     * </p>
     */
    @Operation(summary = "Ai智能分析")
    @PostMapping("/smart/analysis")
    @PreAuthorize("@myExpressionUtil.myAuthority('appointment:manager')")
    public R smartAnalysis() {
        return R.ok(appointmentService.smartAnalysis());
    }

    /**
     * 导出预约记录到Excel文件
     * <p>
     * 接口路径: GET /home/export
     * 请求参数:
     *   - response: HTTP响应对象，用于文件下载
     *   - query: 预约查询条件（filter by status, name, etc.）
     * 业务逻辑: 最多导出10000条记录，将预约列表数据转换为导出VO再生成Excel
     * </p>
     */
//    @Operation(summary = "导出预约记录Excel")
//    @Log(title = "预约记录导出", businessType = BusinessType.EXPORT)
//    @GetMapping("/export")
//    @PreAuthorize("@myExpressionUtil.myAuthority('appointment:manager')")
//    public void export(HttpServletResponse response,
//                       ManagerAppointmentQuery query) {
//        // 设置分页参数，最多导出10000条
//        PageQuery pageQuery = new PageQuery();
//        pageQuery.setPageNum(1);
//        pageQuery.setPageSize(10000);
//        // 查询预约数据
//        Page<ManagerAppointmentListVo> result = appointmentService.page(pageQuery, query);
//        List<ManagerAppointmentListVo> records = result.getRecords();
//        // 转换为导出VO
//        List<AppointmentExportVo> exportList = new ArrayList<>();
//        for (ManagerAppointmentListVo vo : records) {
//            AppointmentExportVo export = new AppointmentExportVo();
//            BeanUtils.copyProperties(vo, export);
//            exportList.add(export);
//        }
//        // 使用EasyExcel工具类导出
//        EasyExcelUtils.export(response, "预约记录", "预约记录",
//                AppointmentExportVo.class, exportList);
//    }

}
