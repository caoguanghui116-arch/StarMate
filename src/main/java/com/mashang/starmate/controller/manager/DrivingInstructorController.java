
package com.mashang.starmate.controller.manager;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mashang.starmate.common.utils.EasyExcelUtils;
import com.mashang.starmate.domain.param.manager.create.DrivingInstructorCreate;
import com.mashang.starmate.domain.param.manager.update.DrivingInstructorUpdate;
import com.mashang.starmate.domain.param.manager.update.DrivingScheduleUpdateDTO;
import com.mashang.starmate.domain.vo.export.InstructorExportVo;
import com.mashang.starmate.domain.vo.manager.DrivingInstructorListVo;
import com.mashang.starmate.domain.vo.manager.DrivingOneInstructorVo;
import com.mashang.starmate.domain.vo.manager.DrivingRatingStudentVO;
import com.mashang.starmate.service.manager.IDrivingInstructorService;
import com.mashang.starmate.common.annotation.Log;
import com.mashang.starmate.controller.base.BaseController;
import com.mashang.starmate.common.vo.R;
import com.mashang.starmate.common.page.PageQuery;
import com.mashang.starmate.common.page.TableDataInfo;
import com.mashang.starmate.common.enums.BusinessType;

import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 管理端--教练管理控制器
 * <p>
 * 负责驾校管理后台的教练信息维护和排班管理，包括：
 * 1. 教练列表分页查询与关键词搜索
 * 2. 教练详细信息查看
 * 3. 教练状态统计
 * 4. 学员对教练的评分评论查询（支持时间、星级筛选）
 * 5. 新增/修改教练信息
 * 6. 教练时段安排（排班矩阵）的查询和更新
 * 7. 教练信息导出Excel
 * </p>
 *
 * @author StarMate
 */
@Slf4j
@RestController
@Tag(name = "管理端--教练管理")
@RequestMapping("/instructorManager")
public class DrivingInstructorController extends BaseController {

    /**
     * 教练服务（核心业务：教练CRUD、排班管理、评分查询、状态统计）
     */
    @Autowired
    private IDrivingInstructorService drivingInstructorService;

    /**
     * 分页查询教练列表
     * <p>
     * 接口路径: GET /instructorManager/list
     * 请求参数: pageQuery - 分页参数
     * 返回值: TableDataInfo 分页教练列表数据
     * </p>
     */
    @GetMapping("/list")
    @Operation(summary = "分页查询教练列表")
    @PreAuthorize("@myExpressionUtil.myAuthority('instructor:manager')")
    public TableDataInfo<DrivingInstructorListVo> list(PageQuery pageQuery) {
        Page<DrivingInstructorListVo> drivingInstructorListVoPage = new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize());
        Page<DrivingInstructorListVo> list = drivingInstructorService.getList(drivingInstructorListVoPage);
        return getDataTable(list.getRecords(), list.getTotal());
    }

    /**
     * 查询教练详细信息
     * <p>
     * 接口路径: GET /instructorManager/selectOne
     * 请求参数: instructorId - 教练ID（必填）
     * 返回值: R 包含教练详情VO
     * </p>
     */
    @GetMapping("/selectOne")
    @Operation(summary = "查询教练详细信息")
    @PreAuthorize("@myExpressionUtil.myAuthority('instructor:manager')")
    public R selectOne(@RequestParam("instructorId") Long instructorId) {
        DrivingOneInstructorVo instructor = drivingInstructorService.getByInstructorId(instructorId);
        if (instructor == null) {
            return R.fail("该用户不存在");
        }
        return R.ok(instructor);
    }

    /**
     * 按教练姓名搜索教练
     * <p>
     * 接口路径: GET /instructorManager/selectInstructor
     * 请求参数:
     *   - instructorName: 教练名称（模糊搜索）
     *   - pageQuery: 分页参数
     * 返回值: TableDataInfo 分页搜索结果
     * </p>
     */
    @GetMapping("/selectInstructor")
    @Operation(summary = "搜索教练")
    @PreAuthorize("@myExpressionUtil.myAuthority('instructor:manager')")
    public TableDataInfo<DrivingOneInstructorVo> selectInstructor(@RequestParam("instructorName") String instructorName, PageQuery pageQuery) {
        Page<DrivingOneInstructorVo> page = new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize());
        Page<DrivingOneInstructorVo> instructor = drivingInstructorService.getByInstructorName(instructorName, page);
        if (instructor == null) {
            return new TableDataInfo<>();
        }
        return getDataTable(instructor.getRecords(), instructor.getTotal());
    }

    /**
     * 查询所有教练状态统计
     * <p>
     * 接口路径: GET /instructorManager/selectAllStatus
     * 返回值: R 包含各状态教练数量的统计信息
     * 业务逻辑: 统计在职、离职、休假等各状态教练数量
     * </p>
     */
    @GetMapping("/selectAllStatus")
    @Operation(summary = "查看所有教练状态")
    @PreAuthorize("@myExpressionUtil.myAuthority('instructor:manager')")
    public R selectAllStatus() {
        return R.ok(drivingInstructorService.getAllStatus());
    }

    /**
     * 查看学员对教练的评分评论
     * <p>
     * 接口路径: GET /instructorManager/getRating
     * 请求参数:
     *   - instructorId: 教练ID
     *   - pageQuery: 分页参数
     *   - timeFilter: 时间筛选（all全部/ week最近一周/ month最近一月/ quarter最近三月）
     *   - scoreLevel: 星级筛选（one一星/two二星/three三星/four四星/five五星/all全部）
     * 返回值: TableDataInfo 分页评分评论列表
     * 业务逻辑: 支持按时间范围和评分等级双重筛选
     * </p>
     */
    @GetMapping("/getRating")
    @Operation(summary = "查看教练评论")
    @PreAuthorize("@myExpressionUtil.myAuthority('instructor:manager')")
    public TableDataInfo<DrivingRatingStudentVO> getRating(@RequestParam("instructorId") Long instructorId,
                                                           PageQuery pageQuery,
                                                           @RequestParam(value = "timeFilter", required = false, defaultValue = "all")
                                                               @Parameter(
                                                                       description = "时间筛选，可选值：all(全部时间), week(最近一周), month(最近一月), quarter(最近三月)",
                                                                       example = "week"
                                                               ) String timeFilter,
                                                           @RequestParam(value = "scoreLevel", required = false, defaultValue = "all")
                                                               @Parameter(
                                                                       description = "评分等级，可选值：one(一星),two(二星),three(三星),four(四星),five(五星),all(全部)",
                                                                       example = "one"
                                                               ) String scoreLevel) {
        Page<DrivingRatingStudentVO> drivingRatingPage = new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize());
        Page<DrivingRatingStudentVO> rating = drivingInstructorService.getRatingByInstructorWithStudentInfo(instructorId, drivingRatingPage, timeFilter, scoreLevel);
        // 如果没有评论数据，返回空列表但附上提示信息
        if (rating == null || rating.getTotal() == 0) {
            TableDataInfo<DrivingRatingStudentVO> dataInfo = new TableDataInfo<>();
            dataInfo.setCode(200);
            dataInfo.setMsg("该教练在" + scoreLevel + "下没有评论");
            dataInfo.setTotal(0L);
            dataInfo.setRows(new ArrayList<>());
            return dataInfo;
        }
        return getDataTable(rating.getRecords(), rating.getTotal());
    }

    /**
     * 新增教练信息
     * <p>
     * 接口路径: POST /instructorManager/createInstructor
     * 请求参数: drivingInstructorCreate - 教练创建参数
     * 返回值: R 包含新创建的教练信息VO
     * </p>
     */
    @PostMapping("/createInstructor")
    @Operation(summary = "新增教练")
    @PreAuthorize("@myExpressionUtil.myAuthority('instructor:manager')")
    public R insert(DrivingInstructorCreate drivingInstructorCreate) {
        DrivingInstructorListVo insert = drivingInstructorService.insert(drivingInstructorCreate);
        if (insert == null) {
            return R.fail("新增失败");
        }
        return R.ok(insert);
    }

    /**
     * 修改教练信息
     * <p>
     * 接口路径: PUT /instructorManager/updateInstructor
     * 请求参数: drivingInstructorUpdate - 教练更新参数
     * 返回值: R 包含更新后的教练信息VO
     * </p>
     */
    @PutMapping("/updateInstructor")
    @Operation(summary = "修改教练")
    @PreAuthorize("@myExpressionUtil.myAuthority('instructor:manager')")
    public R update(DrivingInstructorUpdate drivingInstructorUpdate) {
        DrivingInstructorListVo update = drivingInstructorService.update(drivingInstructorUpdate);
        if (update == null) {
            return R.fail("修改失败");
        }
        return R.ok(update);
    }

    /**
     * 查询教练时段安排表（排班矩阵）
     * <p>
     * 接口路径: GET /instructorManager/matrix/with-week
     * 请求参数: instructorId - 教练ID
     * 返回值: Map 包含排班矩阵二维数组、星期名称、时间段标签
     * 业务逻辑: 返回7天 x 19个时段（4:00-23:00）的排班矩阵
     * </p>
     */
    @Operation(summary = "查询时段安排表")
    @GetMapping("/matrix/with-week")
    @PreAuthorize("@myExpressionUtil.myAuthority('instructor:manager')")
    public Map<String, Object> getScheduleMatrixWithWeek(@RequestParam("instructorId") Long instructorId) {
        int[][] matrix = drivingInstructorService.createScheduleMatrixFromDB(instructorId);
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

    /**
     * 部分更新教练时段安排
     * <p>
     * 接口路径: POST /instructorManager/updatePartialSchedule
     * 请求参数: dto - 包含教练ID、星期列表、时间段列表、状态（-1=删除,0=不可用,1=可用）
     * 返回值: R 更新结果
     * 业务逻辑:
     *   1. 校验教练ID有效性
     *   2. 校验weekDay在1-7范围内
     *   3. 校验状态参数为-1、0或1
     *   4. 校验时间段索引在0-18范围内
     *   5. 执行部分排班更新
     * </p>
     */
    @Operation(summary = "更新部分时段安排")
    @PostMapping("/updatePartialSchedule")
    @PreAuthorize("@myExpressionUtil.myAuthority('instructor:manager')")
    public R updatePartialSchedule(DrivingScheduleUpdateDTO dto) {
        try {
            // 参数验证：教练ID
            if (dto.getInstructorId() == null || dto.getInstructorId() <= 0) {
                return R.fail("教练ID无效");
            }

            // 参数验证：星期列表（1-7）
            List<Integer> weekDayList = dto.getWeekDayList();
            for (Integer weekDay : weekDayList) {
                if (weekDay == null || weekDay <= 0 || weekDay >= 7) {
                    return R.fail("weekDay必须在1-7内" + weekDay + "不在范围内");
                }
            }

            // 参数验证：状态值（-1删除/0不可用/1可用）
            if (dto.getStatus() == null || (dto.getStatus() != -1 && dto.getStatus() != 0 && dto.getStatus() != 1)) {
                return R.fail("状态参数必须为-1、0或1");
            }

            // 参数验证：时间段索引（0-18共19个时段）
            List<Integer> timeSlotList = dto.getTimeSlotList();
            for (Integer timeSlot : timeSlotList) {
                if (timeSlot == null || timeSlot < 0 || timeSlot >= 19) {
                    return R.fail("时间段索引必须为0-18，无效值: " + timeSlot);
                }
            }

            // 执行部分排班更新
            drivingInstructorService.updatePartialSchedule(dto);
            return R.ok("部分排班更新成功，共更新" + dto.getTimeSlotList().size() + "个时段");
        } catch (Exception e) {
            return R.fail("更新失败: " + e.getMessage());
        }
    }

    /**
     * 导出教练信息Excel
     * <p>
     * 接口路径: GET /instructorManager/export
     * 请求参数: response - HTTP响应对象
     * 业务逻辑: 查询所有教练（最多10000条），转换为导出VO后导出Excel
     * </p>
     */
//    @Operation(summary = "导出教练信息Excel")
//    @Log(title = "教练信息导出", businessType = BusinessType.EXPORT)
//    @GetMapping("/export")
//    @PreAuthorize("@myExpressionUtil.myAuthority('instructor:manager')")
//    public void export(HttpServletResponse response) {
//        Page<DrivingInstructorListVo> page = new Page<>(1, 10000);
//        Page<DrivingInstructorListVo> result = drivingInstructorService.getList(page);
//        List<InstructorExportVo> exportList = new ArrayList<>();
//        for (DrivingInstructorListVo vo : result.getRecords()) {
//            InstructorExportVo exportVo = new InstructorExportVo();
//            BeanUtils.copyProperties(vo, exportVo);
//            exportList.add(exportVo);
//        }
//        EasyExcelUtils.export(response, "教练信息", "教练信息",
//                InstructorExportVo.class, exportList);
//    }

}
