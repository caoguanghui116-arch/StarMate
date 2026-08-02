
package com.mashang.starmate.controller.manager;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mashang.starmate.common.utils.EasyExcelUtils;
import com.mashang.starmate.domain.entity.DrivingChapter;
import com.mashang.starmate.domain.entity.DrivingCourse;
import com.mashang.starmate.domain.entity.DrivingSection;
import com.mashang.starmate.domain.param.manager.create.DrivingChapterCreate;
import com.mashang.starmate.domain.param.manager.create.DrivingCourseCreate;
import com.mashang.starmate.domain.param.manager.create.DrivingSectionCreate;
import com.mashang.starmate.domain.param.manager.query.DrivingCourseQuery;
import com.mashang.starmate.domain.param.manager.update.DrivingChapterUpdate;
import com.mashang.starmate.domain.param.manager.update.DrivingCourseUpdate;
import com.mashang.starmate.domain.param.manager.update.DrivingSectionUpdate;
import com.mashang.starmate.domain.vo.export.CourseExportVo;
import com.mashang.starmate.domain.vo.manager.DrivingCourseDtlVo;
import com.mashang.starmate.domain.vo.manager.DrivingCourseListVo;
import com.mashang.starmate.domain.vo.manager.DrivingLearningMaterialsVo;
import com.mashang.starmate.mapping.manager.DrivingChapterMapping;
import com.mashang.starmate.mapping.manager.DrivingCourseMapping;
import com.mashang.starmate.service.manager.IDrivingChapterService;
import com.mashang.starmate.service.manager.IDrivingCourseService;
import com.mashang.starmate.service.manager.IDrivingSectionService;
import com.mashang.starmate.common.annotation.Log;
import com.mashang.starmate.controller.base.BaseController;
import com.mashang.starmate.common.vo.R;
import com.mashang.starmate.common.page.PageQuery;
import com.mashang.starmate.common.page.TableDataInfo;
import com.mashang.starmate.common.enums.BusinessType;
import com.mashang.starmate.common.utils.StringUtils;

import lombok.extern.slf4j.Slf4j;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.List;

/**
 * 管理端--课程管理控制器
 * <p>
 * 负责驾校管理后台的课程体系管理，采用三级结构（课程 -> 章 -> 小节），包括：
 * 1. 课程管理：列表查询、详情查看、新增/修改/删除课程、导出Excel
 * 2. 课程统计：理论课程数、实操课程数、进行中课程数、已结束课程数
 * 3. 章管理：课程的下一级分组，新增/修改/删除章
 * 4. 小节管理：章下面的具体学习内容，新增/修改/删除小节
 * </p>
 *
 * @author StarMate
 */
@Slf4j
@Tag(name = "管理端--课程管理")
@RestController
@RequestMapping("/drivingCourse")
public class DrivingCourseController extends BaseController {


    /**
     * 课程服务（课程CRUD操作）
     */
    @Autowired
    private IDrivingCourseService drivingCourseService;

    /**
     * 章服务（章CRUD操作）
     */
    @Autowired
    private IDrivingChapterService drivingChapterService;

    /**
     * 小节服务（小节CRUD操作）
     */
    @Autowired
    private IDrivingSectionService drivingSectionService;

    /**
     * 分页查询课程列表
     * <p>
     * 接口路径: GET /drivingCourse/list
     * 请求参数:
     *   - pageQuery: 分页参数
     *   - drivingCourseQuery: 查询条件（课程名称、类型、状态）
     * 返回值: TableDataInfo 分页课程列表，每个课程附带其下的章列表
     * 业务逻辑:
     *   1. 根据课程名称模糊搜索、类型和状态精确匹配
     *   2. 查询每个课程下的章作为"学习资料"列表返回
     * </p>
     */
    @GetMapping("/list")
    @Operation(summary = "分页查询课程列表")
    @PreAuthorize("@myExpressionUtil.myAuthority('course:manager')")
    public TableDataInfo<List<DrivingCourseListVo>> list(@Validated PageQuery pageQuery,
                                                         DrivingCourseQuery drivingCourseQuery) {
        Page<DrivingCourse> page = new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize());
        LambdaQueryWrapper<DrivingCourse> lqw = new LambdaQueryWrapper<>();
        // 课程名称模糊搜索
        lqw.like(StringUtils.isNotEmpty(drivingCourseQuery.getCourseName()), DrivingCourse::getCourseName,
                drivingCourseQuery.getCourseName());
        // 课程类型精确匹配（0-理论，1-实操）
        lqw.eq(StringUtils.isNotEmpty(drivingCourseQuery.getType()),
                DrivingCourse::getType, drivingCourseQuery.getType());
        // 课程状态精确匹配（0-进行中，2-已结束）
        lqw.eq(StringUtils.isNotEmpty(drivingCourseQuery.getStatus()),
                DrivingCourse::getStatus, drivingCourseQuery.getStatus());
        lqw.orderByDesc(DrivingCourse::getCourseId);
        Page<DrivingCourse> result = drivingCourseService.page(page, lqw);

        List<DrivingCourse> records = result.getRecords();
        List<DrivingCourseListVo> courseListVos = DrivingCourseMapping.INSTANCE.toList(records);
        System.out.println(courseListVos);

        // 为每个课程查询其下属的章列表
        for (DrivingCourseListVo record : courseListVos) {
            Long courseId = record.getCourseId();
            LambdaQueryWrapper<DrivingChapter> lambdaQueryWrapper = new LambdaQueryWrapper<>();
            lambdaQueryWrapper.in(DrivingChapter::getCourseId, courseId);
            List<DrivingChapter> drivingChapters = drivingChapterService.list(lambdaQueryWrapper);
            List<DrivingLearningMaterialsVo> list = new ArrayList<>();
            for (DrivingChapter drivingChapter : drivingChapters) {
                Long chapterId = drivingChapter.getChapterId();
                String chapterName = drivingChapter.getChapterName();
                DrivingLearningMaterialsVo drivingLearningMaterialsVo = new DrivingLearningMaterialsVo();
                drivingLearningMaterialsVo.setMaterialsId(chapterId);
                drivingLearningMaterialsVo.setMaterialsName(chapterName);
                list.add(drivingLearningMaterialsVo);
            }
            record.setDrivingLearningMaterialsVos(list);
        }

        System.out.println(courseListVos);
        return getDataTable(courseListVos, result.getTotal());
    }

    /**
     * 查询课程详情（包含章和小节树形结构）
     * <p>
     * 接口路径: GET /drivingCourse/dtl/{courseId}
     * 路径参数: courseId - 课程ID
     * 返回值: R 包含课程详情VO（课程信息、章列表、小节列表）
     * </p>
     */
    @Operation(summary = "查询课程详情")
    @GetMapping("/dtl/{courseId}")
    @PreAuthorize("@myExpressionUtil.myAuthority('course:manager')")
    public R selectById(@PathVariable Long courseId) {
        DrivingCourseDtlVo drivingCourseDtlVo = drivingCourseService.selectByCourseId(courseId);
        if (drivingCourseDtlVo != null) {
            return R.ok(drivingCourseDtlVo);
        } else {
            return R.fail();
        }
    }

    /**
     * 新增课程
     * <p>
     * 接口路径: POST /drivingCourse/createCourse
     * 请求参数: drivingCourseCreate - 课程创建参数（课程名称、类型等）
     * 返回值: R 创建结果
     * 业务逻辑: 创建前检查课程名称是否已存在（去重）
     * </p>
     */
    @Operation(summary = "新增课程")
    @PostMapping("/createCourse")
    @PreAuthorize("@myExpressionUtil.myAuthority('course:manager')")
    public R createCourse(@RequestBody DrivingCourseCreate drivingCourseCreate) {
        DrivingCourse create = DrivingCourseMapping.INSTANCE.toCreate(drivingCourseCreate);
        // 校验课程名称唯一性
        LambdaQueryWrapper<DrivingCourse> lqw = new LambdaQueryWrapper<>();
        lqw.eq(StringUtils.isNotEmpty(drivingCourseCreate.getCourseName()),
                DrivingCourse::getCourseName, drivingCourseCreate.getCourseName());
        long count = drivingCourseService.count(lqw);
        if (count > 0) {
            return R.fail("已存在此课程名称");
        }
        boolean save = drivingCourseService.save(create);
        return toR(save);
    }

    /**
     * 修改课程
     * <p>
     * 接口路径: PUT /drivingCourse/updateCourse
     * 请求参数: drivingCourseUpdate - 课程更新参数
     * 返回值: R 修改结果
     * 业务逻辑: 修改前检查课程名称是否与其他课程冲突（排除自身）
     * </p>
     */
    @Operation(summary = "修改课程")
    @PutMapping("/updateCourse")
    @PreAuthorize("@myExpressionUtil.myAuthority('course:manager')")
    public R updateCourse(@RequestBody DrivingCourseUpdate drivingCourseUpdate) {
        DrivingCourse update = DrivingCourseMapping.INSTANCE.toUpdate(drivingCourseUpdate);
        // 校验修改后的课程名称是否与其他课程冲突
        LambdaQueryWrapper<DrivingCourse> lqw = new LambdaQueryWrapper<>();
        lqw.eq(StringUtils.isNotEmpty(drivingCourseUpdate.getCourseName()),
                DrivingCourse::getCourseName, drivingCourseUpdate.getCourseName());
        lqw.ne(DrivingCourse::getCourseId, drivingCourseUpdate.getCourseId());
        long count = drivingCourseService.count(lqw);
        if (count > 0) {
            return R.fail("已存在此课程名称");
        }
        boolean b = drivingCourseService.updateById(update);
        return toR(b);
    }

    /**
     * 删除课程
     * <p>
     * 接口路径: DELETE /drivingCourse/deleteCourseId/{courseId}
     * 路径参数: courseId - 课程ID
     * 返回值: R 删除结果
     * 业务逻辑: 删除前检查课程下是否存在章，有章则不允许删除（级联保护）
     * </p>
     */
    @Operation(summary = "删除课程")
    @DeleteMapping("deleteCourseId/{courseId}")
    @PreAuthorize("@myExpressionUtil.myAuthority('course:manager')")
    public R deleteCourse(@PathVariable Long courseId) {
        // 检查课程下是否存在章，防止孤儿数据
        LambdaQueryWrapper<DrivingChapter> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(DrivingChapter::getCourseId, courseId);
        List<DrivingChapter> drivingChapters = drivingChapterService.list(lambdaQueryWrapper);
        if (CollectionUtils.isNotEmpty(drivingChapters)) {
            return R.fail("课程下存在章");
        }
        boolean b = drivingCourseService.removeById(courseId);
        return toR(b);
    }

    /**
     * 统计理论课程数量
     * <p>
     * 接口路径: GET /drivingCourse/theoreticalCourses/count
     * 返回值: R 包含理论课程总数（type=0）
     * </p>
     */
    @Operation(summary = "统计理论课程")
    @GetMapping("/theoreticalCourses/count")
    @PreAuthorize("@myExpressionUtil.myAuthority('course:manager')")
    public R theoreticalCourses(){
        LambdaQueryWrapper<DrivingCourse> theoreticalCourses = new LambdaQueryWrapper<>();
        theoreticalCourses.eq(DrivingCourse::getType, "0"); // type=0 表示理论课程
        long count = drivingCourseService.count(theoreticalCourses);
        if (count > 0) {
            System.out.println("查询到的理论数量为" + count);
            return R.ok(count);
        } else {
            count = 0;
            return R.ok(count);
        }
    }

    /**
     * 统计实操课程数量
     * <p>
     * 接口路径: GET /drivingCourse/practicalCourses/count
     * 返回值: R 包含实操课程总数（type=1）
     * </p>
     */
    @Operation(summary = "统计实操课程")
    @GetMapping("/practicalCourses/count")
    @PreAuthorize("@myExpressionUtil.myAuthority('course:manager')")
    public R practicalCourses() {
        LambdaQueryWrapper<DrivingCourse> practicalCourses = new LambdaQueryWrapper<>();
        practicalCourses.eq(DrivingCourse::getType, "1"); // type=1 表示实操课程
        long count = drivingCourseService.count(practicalCourses);
        if (count > 0) {
            System.out.println("查询到的实操数量为" + count);
            return R.ok(count);
        } else {
            count = 0;
            return R.ok(count);
        }
    }

    /**
     * 统计进行中课程数量
     * <p>
     * 接口路径: GET /drivingCourse/ingCourses/count
     * 返回值: R 包含进行中课程总数（status=0）
     * </p>
     */
    @Operation(summary = "统计进行中课程")
    @GetMapping("/ingCourses/count")
    @PreAuthorize("@myExpressionUtil.myAuthority('course:manager')")
    public R ingCourses() {
        LambdaQueryWrapper<DrivingCourse> ingCourses = new LambdaQueryWrapper<>();
        ingCourses.eq(DrivingCourse::getStatus, "0"); // status=0 表示进行中
        long count = drivingCourseService.count(ingCourses);
        if (count > 0) {
            System.out.println("查询到的进行中的课程数量为" + count);
            return R.ok(count);
        } else {
            count = 0;
            return R.ok(count);
        }
    }

    /**
     * 统计已结束课程数量
     * <p>
     * 接口路径: GET /drivingCourse/overCourses/count
     * 返回值: R 包含已结束课程总数（status=2）
     * </p>
     */
    @Operation(summary = "统计已结束课程")
    @GetMapping("/overCourses/count")
    @PreAuthorize("@myExpressionUtil.myAuthority('course:manager')")
    public R overCourses() {
        LambdaQueryWrapper<DrivingCourse> overCourses = new LambdaQueryWrapper<>();
        overCourses.eq(DrivingCourse::getStatus, "2"); // status=2 表示已结束
        long count = drivingCourseService.count(overCourses);
        if (count > 0) {
            System.out.println("查询到的结束的课程数量为" + count);
            return R.ok(count);
        } else {
            count = 0;
            return R.ok(count);
        }
    }

    /**
     * 新增章（课程的二级分组）
     * <p>
     * 接口路径: POST /drivingCourse/createChapter
     * 请求参数: drivingChapterCreate - 章创建参数（章名称、所属课程ID等）
     * 返回值: R 创建结果
     * 业务逻辑: 创建前检查同课程下章名称是否已存在
     * </p>
     */
    @Operation(summary = "新增章")
    @PostMapping("/createChapter")
    @PreAuthorize("@myExpressionUtil.myAuthority('course:manager')")
    public R createChapter(@RequestBody DrivingChapterCreate drivingChapterCreate) {
        DrivingChapter create = DrivingChapterMapping.INSTANCE.toCreate(drivingChapterCreate);
        // 校验章名称唯一性
        LambdaQueryWrapper<DrivingChapter> lqw = new LambdaQueryWrapper<>();
        lqw.eq(StringUtils.isNotEmpty(drivingChapterCreate.getChapterName()),
                DrivingChapter::getChapterName, drivingChapterCreate.getChapterName());
        long count = drivingChapterService.count(lqw);
        if (count > 0) {
            return R.fail("已存在此课程名称");
        }
        boolean save = drivingChapterService.save(create);
        return toR(save);
    }

    /**
     * 修改章信息
     * <p>
     * 接口路径: PUT /drivingCourse/updateChapter
     * 请求参数: drivingChapterUpdate - 章更新参数
     * 返回值: R 修改结果
     * 业务逻辑: 修改前检查同课程下章名称是否与其他章冲突（排除自身）
     * </p>
     */
    @Operation(summary = "修改章")
    @PutMapping("/updateChapter")
    @PreAuthorize("@myExpressionUtil.myAuthority('course:manager')")
    public R updateChapter(@RequestBody DrivingChapterUpdate drivingChapterUpdate) {
        DrivingChapter update = DrivingChapterMapping.INSTANCE.toUpdate(drivingChapterUpdate);
        LambdaQueryWrapper<DrivingChapter> lqw = new LambdaQueryWrapper<>();
        lqw.eq(StringUtils.isNotEmpty(drivingChapterUpdate.getChapterName()),
                DrivingChapter::getChapterName, drivingChapterUpdate.getChapterName());
        lqw.eq(StringUtils.isNotNull(drivingChapterUpdate.getCourseId()),
                DrivingChapter::getCourseId, drivingChapterUpdate.getCourseId());
        lqw.ne(StringUtils.isNotNull(drivingChapterUpdate.getChapterId()),
                DrivingChapter::getChapterId, drivingChapterUpdate.getChapterId());
        long count = drivingChapterService.count(lqw);
        if (count > 0) {
            return R.fail("该课程下已存在此章名称");
        }
        boolean b = drivingChapterService.updateById(update);
        return toR(b);
    }

    /**
     * 删除章
     * <p>
     * 接口路径: DELETE /drivingCourse/deleteChapterId/{chapterId}
     * 路径参数: chapterId - 章ID
     * 返回值: R 删除结果
     * 业务逻辑: 删除前检查章下是否存在小节，有小节则不允许删除（级联保护）
     * </p>
     */
    @Operation(summary = "删除章")
    @DeleteMapping("/deleteChapterId/{chapterId}")
    @PreAuthorize("@myExpressionUtil.myAuthority('course:manager')")
    public R deleteChapter(@PathVariable Long chapterId) {
        // 检查章下是否存在小节
        LambdaQueryWrapper<DrivingSection> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(DrivingSection::getChapterId, chapterId);
        List<DrivingSection> list = drivingSectionService.list(lambdaQueryWrapper);
        if (CollectionUtils.isNotEmpty(list)) {
            return R.fail("章下存在数据");
        }
        boolean b = drivingChapterService.removeById(chapterId);
        return toR(b);
    }

    /**
     * 新增小节（章下的具体学习内容）
     * <p>
     * 接口路径: POST /drivingCourse/createSection
     * 请求参数: drivingSectionCreate - 小节创建参数
     * 返回值: R 创建结果
     * </p>
     */
    @Operation(summary = "新增小节")
    @PostMapping("/createSection")
    @PreAuthorize("@myExpressionUtil.myAuthority('course:manager')")
    public R createSection(@RequestBody DrivingSectionCreate drivingSectionCreate) {
        int save = drivingSectionService.insertSection(drivingSectionCreate);
        return toR(save);
    }

    /**
     * 修改小节
     * <p>
     * 接口路径: POST /drivingCourse/updateSection
     * 请求参数: drivingSectionUpdate - 小节更新参数
     * 返回值: R 修改结果
     * </p>
     */
    @Operation(summary = "修改小节")
    @PostMapping("/updateSection")
    @PreAuthorize("@myExpressionUtil.myAuthority('course:manager')")
    public R createSection(@RequestBody DrivingSectionUpdate drivingSectionUpdate) {
        int updated = drivingSectionService.updateSection(drivingSectionUpdate);
        return toR(updated);
    }

    /**
     * 删除小节
     * <p>
     * 接口路径: DELETE /drivingCourse/deleteSectionId/{sectionId}
     * 路径参数: sectionId - 小节ID
     * 返回值: R 删除结果
     * </p>
     */
    @Operation(summary = "删除小节")
    @DeleteMapping("deleteSectionId/{sectionId}")
    @PreAuthorize("@myExpressionUtil.myAuthority('course:manager')")
    public R removeSection(@PathVariable Long sectionId){
        boolean b = drivingSectionService.removeById(sectionId);
        return toR(b);
    }

    /**
     * 导出课程信息Excel
     * <p>
     * 接口路径: GET /drivingCourse/export
     * 请求参数: response - HTTP响应对象
     * 业务逻辑: 查询所有课程数据，转换为导出VO后使用EasyExcel导出
     * </p>
     */
//    @Operation(summary = "导出课程信息Excel")
//    @Log(title = "课程信息导出", businessType = BusinessType.EXPORT)
//    @GetMapping("/export")
//    @PreAuthorize("@myExpressionUtil.myAuthority('course:manager')")
//    public void export(HttpServletResponse response) {
//        List<DrivingCourse> list = drivingCourseService.list();
//        List<CourseExportVo> exportList = new ArrayList<>();
//        for (DrivingCourse entity : list) {
//            CourseExportVo vo = new CourseExportVo();
//            BeanUtils.copyProperties(entity, vo);
//            exportList.add(vo);
//        }
//        EasyExcelUtils.export(response, "课程信息", "课程信息",
//                CourseExportVo.class, exportList);
//    }

}
