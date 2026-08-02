
package com.mashang.starmate.controller.manager;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mashang.starmate.domain.entity.DrivingBillRecord;
import com.mashang.starmate.domain.entity.DrivingPay;
import com.mashang.starmate.domain.param.manager.query.DrivingBillRecordQuery;
import com.mashang.starmate.common.utils.EasyExcelUtils;
import com.mashang.starmate.domain.vo.export.BillRecordExportVo;
import com.mashang.starmate.domain.vo.export.PayRecordExportVo;
import com.mashang.starmate.domain.vo.manager.DrivingBillMonthMessageVo;
import com.mashang.starmate.domain.vo.manager.DrivingBillRecordListVo;
import com.mashang.starmate.domain.vo.manager.DrivingBillYearMessageVo;
import com.mashang.starmate.domain.vo.manager.DrivingGroupMonthVo;
import com.mashang.starmate.service.manager.IDrivingBillRecordService;
import com.mashang.starmate.service.student.IPayService;
import com.mashang.starmate.common.annotation.Log;
import com.mashang.starmate.controller.base.BaseController;
import com.mashang.starmate.common.vo.R;
import com.mashang.starmate.common.page.PageQuery;
import com.mashang.starmate.common.page.TableDataInfo;
import com.mashang.starmate.common.enums.BusinessType;
import com.mashang.starmate.common.utils.ExcelUtil;

import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 管理端--财务管理控制器
 * <p>
 * 负责驾校管理后台的财务相关业务，包括：
 * 1. 账单记录的增删改查与分页查询
 * 2. 年度/月度财务报表汇总与Excel导出
 * 3. 月度收入趋势查询
 * 4. 支付记录的查询与Excel导出
 * 5. 财务报表导出
 * </p>
 *
 * @author StarMate
 */
@Slf4j
@Tag(name = "管理端--财务管理")
@RestController
@RequestMapping("/drivingBillRecord")
public class DrivingBillRecordController extends BaseController {

    /**
     * 账单记录服务（核心业务逻辑：账单CRUD、年报月报查询）
     */
    @Autowired
    private IDrivingBillRecordService drivingBillRecordService;

    /**
     * 支付服务（支付记录查询与管理）
     */
    @Autowired
    private IPayService payService;

    /**
     * 分页查询财务信息（账单记录列表）
     * <p>
     * 接口路径: GET /drivingBillRecord/list
     * 请求参数:
     *   - pageQuery: 分页参数（pageNum, pageSize）
     *   - drivingBillRecordQuery: 查询条件
     * 返回值: TableDataInfo 分页数据，包含账单记录列表和总数
     * </p>pay:manager
     */
    @Operation(summary = "分页查询财务信息")
    @GetMapping("/list")
    @PreAuthorize("@myExpressionUtil.myAuthority('pay:manager')")
    public TableDataInfo<List<DrivingBillRecordListVo>> select(@Validated PageQuery pageQuery,
                                                               @Validated DrivingBillRecordQuery drivingBillRecordQuery) {
        Page<DrivingBillRecordListVo> page = new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize());
        Page<DrivingBillRecordListVo> query = drivingBillRecordService.queryBillRecord(page, drivingBillRecordQuery);
        return getDataTable(query.getRecords(), query.getTotal());
    }

    /**
     * 查询年度财务汇总
     * <p>
     * 接口路径: GET /drivingBillRecord/year/queryAll
     * 请求参数: year - 查询年度（如"2026"）
     * 返回值: DrivingBillYearMessageVo 年度财务报表（包含各月汇总、总收入、总支出等）
     * </p>
     */
    @Operation(summary = "年度财务汇总")
    @GetMapping("/year/queryAll")
    @PreAuthorize("@myExpressionUtil.myAuthority('pay:manager')")
    public R<DrivingBillYearMessageVo> queryAll(@Parameter(description = "查询年度财务的时间") @RequestParam String year) {
        DrivingBillYearMessageVo drivingBillYearMessageVo = drivingBillRecordService.queryAll(year);
        if (drivingBillYearMessageVo != null) {
            return R.ok(drivingBillYearMessageVo);
        } else {
            return R.fail();
        }
    }

//    /**
//     * 导出年度财务汇总Excel
//     * <p>
//     * 接口路径: GET /drivingBillRecord/exportYear
//     * 请求参数:
//     *   - response: HTTP响应对象
//     *   - year: 要导出的年份
//     * 业务逻辑: 查询年度汇总数据后使用ExcelUtil导出
//     * </p>
//     */
//    @Operation(summary = "年度财务汇总Excel")
//    @PreAuthorize("@myExpressionUtil.myAuthority('pay:manager')")
//    @Log(title = "年度财务汇总", businessType = BusinessType.EXPORT)
//    @GetMapping("/exportYear")
//    public void exportYear(HttpServletResponse response, @RequestParam String year) throws IOException {
//        DrivingBillYearMessageVo data = drivingBillRecordService.queryAll(year);
//        if (data != null) {
//            new ExcelUtil<>(DrivingBillYearMessageVo.class)
//                    .exportExcel(response, Collections.singletonList(data), year + "年度财务汇总");
//        }
//    }

    /**
     * 查询月度财务报表
     * <p>
     * 接口路径: GET /drivingBillRecord/month/query
     * 请求参数: yearAndMonth - 查询年月（如"2026-01"）
     * 返回值: DrivingBillMonthMessageVo 月度财务报表
     * </p>
     */
    @Operation(summary = "月度财务报表")
    @GetMapping("/month/query")
    @PreAuthorize("@myExpressionUtil.myAuthority('pay:manager')")
    public R<DrivingBillMonthMessageVo> query(@RequestParam String yearAndMonth) {
        DrivingBillMonthMessageVo drivingBillMonthMessageVo = drivingBillRecordService.queryMonthAll(yearAndMonth);
        if (drivingBillMonthMessageVo != null) {
            return R.ok(drivingBillMonthMessageVo);
        } else {
            return R.fail();
        }
    }

    /**
     * 导出月度财务报表Excel
     * <p>
     * 接口路径: GET /drivingBillRecord/exportMonth
     * 请求参数:
     *   - response: HTTP响应对象
     *   - yearAndMonth: 年月标识（如"2026-01"）
     * </p>
     */
//    @Operation(summary = "月度财务报表excel")
//    @Log(title = "月度财务报表", businessType = BusinessType.EXPORT)
//    @GetMapping("/exportMonth")
//    @PreAuthorize("@myExpressionUtil.myAuthority('pay:manager')")
//    public void exportMonth(HttpServletResponse response, @RequestParam String yearAndMonth) throws IOException {
//        DrivingBillMonthMessageVo data = drivingBillRecordService.queryMonthAll(yearAndMonth);
//        if (data != null) {
//            new ExcelUtil<>(DrivingBillMonthMessageVo.class)
//                    .exportExcel(response, Collections.singletonList(data), yearAndMonth + "月度财务报表");
//        }
//    }

    /**
     * 导出全部财务报表Excel
     * <p>
     * 接口路径: GET /drivingBillRecord/export
     * 请求参数: response - HTTP响应对象
     * 业务逻辑: 查询所有账单记录，以当前日期为文件名导出
     * </p>
     */
//    @Operation(summary = "财务报表")
//    @Log(title = "财务报表", businessType = BusinessType.EXPORT)
//    @GetMapping("/export")
//    @PreAuthorize("@myExpressionUtil.myAuthority('pay:manager')")
//    public void export(HttpServletResponse response) throws IOException {
//        List<DrivingBillRecord> list = drivingBillRecordService.list();
//        if (list != null) {
//            new ExcelUtil<>(DrivingBillRecord.class)
//                    .exportExcel(response, list, LocalDateTime.now().
//                            format(DateTimeFormatter.ofPattern("yyyy-MM-dd")) + "财务报表");
//        }
//    }

    /**
     * 查询每月收入趋势
     * <p>
     * 接口路径: GET /drivingBillRecord/income/trend
     * 请求参数: year - 查询年份
     * 返回值: TableDataInfo 包含该年各月收入汇总列表
     * 业务逻辑: 按月份汇总指定年份的收入数据，用于折线图展示
     * </p>
     */
    @Operation(summary = "每月的收入查询")
    @GetMapping("/income/trend")
    @PreAuthorize("@myExpressionUtil.myAuthority('pay:manager')")
    public TableDataInfo<List<DrivingGroupMonthVo>> queryIncomeTrend(@RequestParam String year) {
        List<DrivingGroupMonthVo> trendList = drivingBillRecordService.queryIncomeTrendByYear(year);
        return getDataTable(trendList);
    }

    /**
     * 分页查询支付记录
     * <p>
     * 接口路径: GET /drivingBillRecord/select/pay
     * 请求参数: pageQuery - 分页参数
     * 返回值: TableDataInfo 分页支付记录数据
     * 业务逻辑: 查询账单状态为"0"（未入账）的支付记录，按创建时间倒序排列
     * </p>
     */
    @Operation(summary = "查询支付记录")
    @GetMapping("select/pay")
    @PreAuthorize("@myExpressionUtil.myAuthority('pay:manager')")
    public TableDataInfo<DrivingPay> select(@Validated PageQuery pageQuery) {
        Page<DrivingPay> page = new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize());
        LambdaQueryWrapper<DrivingPay> drivingPayLambdaQueryWrapper = new LambdaQueryWrapper<>();
        // 筛选未入账的支付记录
        drivingPayLambdaQueryWrapper.eq(DrivingPay::getBillStatus, "0");
        // 按创建时间倒序排列
        drivingPayLambdaQueryWrapper.orderByDesc(DrivingPay::getCreateTime);
        Page<DrivingPay> payPage = payService.page(page, drivingPayLambdaQueryWrapper);
        return getDataTable(payPage.getRecords(), payPage.getTotal());
    }

    /**
     * 导出账单记录Excel
     * <p>
     * 接口路径: GET /drivingBillRecord/exportRecord
     * 请求参数:
     *   - response: HTTP响应对象
     *   - query: 查询过滤条件
     * 业务逻辑: 最多导出10000条账单记录
     * </p>
     */
//    @Operation(summary = "导出账单记录Excel")
//    @Log(title = "账单记录导出", businessType = BusinessType.EXPORT)
//    @GetMapping("/exportRecord")
//    @PreAuthorize("@myExpressionUtil.myAuthority('pay:manager')")
//    public void exportRecord(HttpServletResponse response,
//                             @Validated DrivingBillRecordQuery query) {
//        // 设置分页参数，最多导出10000条
//        Page<DrivingBillRecordListVo> page = new Page<>(1, 10000);
//        Page<DrivingBillRecordListVo> result = drivingBillRecordService.queryBillRecord(page, query);
//        List<BillRecordExportVo> exportList = new ArrayList<>();
//        for (DrivingBillRecordListVo vo : result.getRecords()) {
//            BillRecordExportVo export = new BillRecordExportVo();
//            BeanUtils.copyProperties(vo, export);
//            exportList.add(export);
//        }
//        EasyExcelUtils.export(response, "账单记录", "账单记录",
//                BillRecordExportVo.class, exportList);
//    }

    /**
     * 导出支付记录Excel
     * <p>
     * 接口路径: GET /drivingBillRecord/exportPay
     * 请求参数: response - HTTP响应对象
     * 业务逻辑: 查询未入账（billStatus=0）的支付记录，最多10000条，导出为Excel
     * </p>
     */
//    @Operation(summary = "导出支付记录Excel")
//    @Log(title = "支付记录导出", businessType = BusinessType.EXPORT)
//    @GetMapping("/exportPay")
//    @PreAuthorize("@myExpressionUtil.myAuthority('pay:manager')")
//    public void exportPay(HttpServletResponse response) {
//        LambdaQueryWrapper<DrivingPay> wrapper = new LambdaQueryWrapper<>();
//        // 查询未入账的支付记录
//        wrapper.eq(DrivingPay::getBillStatus, "0");
//        wrapper.orderByDesc(DrivingPay::getCreateTime);
//        wrapper.last("LIMIT 10000");
//        List<DrivingPay> list = payService.list(wrapper);
//        List<PayRecordExportVo> exportList = new ArrayList<>();
//        for (DrivingPay entity : list) {
//            PayRecordExportVo vo = new PayRecordExportVo();
//            BeanUtils.copyProperties(entity, vo);
//            exportList.add(vo);
//        }
//        EasyExcelUtils.export(response, "支付记录", "支付记录",
//                PayRecordExportVo.class, exportList);
//    }

    /**
     * 根据支付记录生成账单记录
     * <p>
     * 接口路径: POST /drivingBillRecord/save/{payId}
     * 路径参数: payId - 支付记录ID
     * 业务逻辑: 将指定支付记录转换为账单记录，实现"入账"操作
     * </p>
     */
    @PostMapping("/save/{payId}")
    @PreAuthorize("@myExpressionUtil.myAuthority('pay:manager')")
    @Operation(summary = "添加账单记录")
    public R save(@PathVariable Long payId) {
        int i = drivingBillRecordService.saveDrivingBillRecord(payId);
        return toR(i);
    }

}
