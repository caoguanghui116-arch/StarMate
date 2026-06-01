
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

import com.ruoyi.common.annotation.Log;

import com.ruoyi.common.core.controller.BaseController;

import com.ruoyi.common.core.domain.R;

import com.ruoyi.common.core.page.PageQuery;

import com.ruoyi.common.core.page.TableDataInfo;

import com.ruoyi.common.enums.BusinessType;

import io.swagger.annotations.Api;

import io.swagger.annotations.ApiOperation;

import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.BeanUtils;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;

import java.util.ArrayList;

import java.util.List;

@Slf4j

@RestController

@Api(tags = "管理端--学员管理")

@RequestMapping("/studentManager")

public class DrivingStudentManagerController extends BaseController {

    @Autowired

    private IDrivingStudentManagerService drivingStudentManagerService;

    @GetMapping("/list")

    @ApiOperation("分页查询学员列表")

    public TableDataInfo<DrivingStudentListVo1> getList(PageQuery pageQuery) {

        Page<DrivingStudentListVo1> page = new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize());

        Page<DrivingStudentListVo1> result = drivingStudentManagerService.getList( page);

        return getDataTable(result.getRecords(),result.getTotal());

    }

    @GetMapping("/selectOne")

    @ApiOperation("查询学员个体")

    public TableDataInfo<DrivingStudentListVo1> selectOne(DrivingStudentQuery query,PageQuery pageQuery )  {

        Page<DrivingStudentListVo1> page = new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize());

        Page<DrivingStudentListVo1> page1 = drivingStudentManagerService.selectOne(query, page);

        if (page1.getTotal() <= 0) {

            return new TableDataInfo<>();

        }

        return getDataTable(page1.getRecords(),page1.getTotal());

    }

    @PostMapping("/createStudent")

    @ApiOperation("新增学员")

    public R createStudent( DrivingStudentCreate dto)  {

        DrivingStudentListVo drivingStudentListVo = drivingStudentManagerService.insertStudent(dto);

        if (drivingStudentListVo == null) {

            return R.fail("新增失败");

        }

        return R.ok(drivingStudentListVo);

    }

    @PutMapping("/updateStudent")

    @ApiOperation("修改学员")

    public R updateStudent(DrivingStudentManagerUpdate dto) {

        DrivingStudentListVo drivingStudentListVo = drivingStudentManagerService.updateStudent(dto);

        if (drivingStudentListVo == null) {

            return R.fail("修改失败");

        }

        return R.ok(drivingStudentListVo);

    }

    @DeleteMapping("/studentId")

    @ApiOperation("删除学员信息")

    public R studentId(@RequestParam(value = "studentId", required = true) Long studentId) {

        int i = drivingStudentManagerService.deleteById(studentId);

        if (i>0){

            return R.ok("删除成功");

        }

        return R.fail("删除失败");

    }

    @ApiOperation("导出学员信息Excel")

    @Log(title = "学员信息导出", businessType = BusinessType.EXPORT)

    @GetMapping("/export")

    public void export(HttpServletResponse response) {

        Page<DrivingStudentListVo1> page = new Page<>(1, 10000);

        Page<DrivingStudentListVo1> result = drivingStudentManagerService.getList(page);

        List<StudentExportVo> exportList = new ArrayList<>();

        for (DrivingStudentListVo1 vo : result.getRecords()) {

            StudentExportVo export = new StudentExportVo();

            BeanUtils.copyProperties(vo, export);

            exportList.add(export);

        }

        EasyExcelUtils.export(response, "学员信息", "学员信息",

                StudentExportVo.class, exportList);

    }

}
