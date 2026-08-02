
package com.mashang.starmate.controller.manager;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mashang.starmate.common.utils.EasyExcelUtils;
import com.mashang.starmate.domain.param.manager.create.DrivingStudentCreate;
import com.mashang.starmate.domain.param.manager.query.DrivingStudentQuery;
import com.mashang.starmate.domain.param.manager.update.DrivingStudentManagerUpdate;
import com.mashang.starmate.domain.vo.export.StudentExportVo;
import com.mashang.starmate.domain.vo.manager.DrivingStudentListVo;
import com.mashang.starmate.domain.vo.manager.DrivingStudentListVo1;
import com.mashang.starmate.service.manager.IDrivingStudentManagerService;
import com.mashang.starmate.common.annotation.Log;
import com.mashang.starmate.controller.base.BaseController;
import com.mashang.starmate.common.vo.R;
import com.mashang.starmate.common.page.PageQuery;
import com.mashang.starmate.common.page.TableDataInfo;
import com.mashang.starmate.common.enums.BusinessType;

import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.List;

/**
 * 管理端--学员管理控制器
 * <p>
 * 负责驾校管理后台的学员信息维护管理，包括：
 * 1. 学员列表分页查询
 * 2. 学员条件搜索查询
 * 3. 新增/修改学员信息
 * 4. 删除学员信息
 * 5. 导出学员信息Excel
 * </p>
 *
 * @author StarMate
 */
@Slf4j
@RestController
@Tag(name = "管理端--学员管理")
@RequestMapping("/studentManager")
public class DrivingStudentManagerController extends BaseController {

    /**
     * 学员管理服务（核心业务：学员CRUD、列表查询）
     */
    @Autowired
    private IDrivingStudentManagerService drivingStudentManagerService;

    /**
     * 分页查询学员列表
     * <p>
     * 接口路径: GET /studentManager/list
     * 请求参数: pageQuery - 分页参数
     * 返回值: TableDataInfo 分页学员列表数据
     * </p>
     */
    @GetMapping("/list")
    @Operation(summary = "分页查询学员列表")
    @PreAuthorize("@myExpressionUtil.myAuthority('locatin:manager')")
    public TableDataInfo<DrivingStudentListVo1> getList(PageQuery pageQuery) {
        Page<DrivingStudentListVo1> page = new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize());
        Page<DrivingStudentListVo1> result = drivingStudentManagerService.getList(page);
        return getDataTable(result.getRecords(), result.getTotal());
    }

    /**
     * 按条件搜索学员
     * <p>
     * 接口路径: GET /studentManager/selectOne
     * 请求参数:
     *   - query: 查询条件（学员姓名、手机号、状态等）
     *   - pageQuery: 分页参数
     * 返回值: TableDataInfo 分页搜索结果
     * </p>
     */
    @GetMapping("/selectOne")
    @Operation(summary = "查询学员个体")
    @PreAuthorize("@myExpressionUtil.myAuthority('locatin:manager')")
    public TableDataInfo<DrivingStudentListVo1> selectOne(DrivingStudentQuery query, PageQuery pageQuery) {
        Page<DrivingStudentListVo1> page = new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize());
        Page<DrivingStudentListVo1> page1 = drivingStudentManagerService.selectOne(query, page);
        if (page1.getTotal() <= 0) {
            return new TableDataInfo<>();
        }
        return getDataTable(page1.getRecords(), page1.getTotal());
    }

    /**
     * 新增学员
     * <p>
     * 接口路径: POST /studentManager/createStudent
     * 请求参数: dto - 学员创建参数（姓名、手机号、驾照类型等）
     * 返回值: R 包含新创建的学员信息VO
     * </p>
     */
    @PostMapping("/createStudent")
    @Operation(summary = "新增学员")
    @PreAuthorize("@myExpressionUtil.myAuthority('locatin:manager')")
    public R createStudent(DrivingStudentCreate dto) {
        DrivingStudentListVo drivingStudentListVo = drivingStudentManagerService.insertStudent(dto);
        if (drivingStudentListVo == null) {
            return R.fail("新增失败");
        }
        return R.ok(drivingStudentListVo);
    }

    /**
     * 修改学员信息
     * <p>
     * 接口路径: PUT /studentManager/updateStudent
     * 请求参数: dto - 学员更新参数
     * 返回值: R 包含更新后的学员信息VO
     * </p>
     */
    @PutMapping("/updateStudent")
    @Operation(summary = "修改学员")
    @PreAuthorize("@myExpressionUtil.myAuthority('locatin:manager')")
    public R updateStudent(DrivingStudentManagerUpdate dto) {
        DrivingStudentListVo drivingStudentListVo = drivingStudentManagerService.updateStudent(dto);
        if (drivingStudentListVo == null) {
            return R.fail("修改失败");
        }
        return R.ok(drivingStudentListVo);
    }

    /**
     * 删除学员信息
     * <p>
     * 接口路径: DELETE /studentManager/studentId
     * 请求参数: studentId - 学员ID（必填）
     * 返回值: R 删除结果
     * 业务逻辑: 逻辑删除，标记delFlag为非0
     * </p>
     */
    @DeleteMapping("/studentId")
    @Operation(summary = "删除学员信息")
    @PreAuthorize("@myExpressionUtil.myAuthority('locatin:manager')")
    public R studentId(@RequestParam(value = "studentId", required = true) Long studentId) {
        int i = drivingStudentManagerService.deleteById(studentId);
        if (i > 0) {
            return R.ok("删除成功");
        }
        return R.fail("删除失败");
    }

    /**
     * 导出学员信息Excel
     * <p>
     * 接口路径: GET /studentManager/export
     * 请求参数: response - HTTP响应对象
     * 业务逻辑: 查询所有学员（最多10000条），转换为导出VO后导出Excel
     * </p>
     */
//    @Operation(summary = "导出学员信息Excel")
//    @Log(title = "学员信息导出", businessType = BusinessType.EXPORT)
//    @GetMapping("/export")
//    @PreAuthorize("@myExpressionUtil.myAuthority('locatin:manager')")
//    public void export(HttpServletResponse response) {
//        Page<DrivingStudentListVo1> page = new Page<>(1, 10000);
//        Page<DrivingStudentListVo1> result = drivingStudentManagerService.getList(page);
//        List<StudentExportVo> exportList = new ArrayList<>();
//        for (DrivingStudentListVo1 vo : result.getRecords()) {
//            StudentExportVo export = new StudentExportVo();
//            BeanUtils.copyProperties(vo, export);
//            exportList.add(export);
//        }
//        EasyExcelUtils.export(response, "学员信息", "学员信息",
//                StudentExportVo.class, exportList);
//    }

}
