
package com.mashang.starmate.controller.manager;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.mashang.starmate.domain.entity.DrivingCourseAttribute;
import com.mashang.starmate.domain.entity.DrivingCourseAttributeRecord;
import com.mashang.starmate.domain.entity.DrivingLabel;
import com.mashang.starmate.domain.param.student.create.DrivingCourseAttributeCreate;
import com.mashang.starmate.domain.param.student.update.DrivingCourseAttributeUpdate;
import com.mashang.starmate.domain.vo.student.DrivingCourseAndContentVo;
import com.mashang.starmate.domain.vo.student.DrivingCourseAttributeVO;
import com.mashang.starmate.domain.vo.student.DrivingCourseStudentListVo;
import com.mashang.starmate.mapping.student.DrivingCourseAttributeMapping;
import com.mashang.starmate.service.student.IDrivingContentService;
import com.mashang.starmate.service.student.IDrivingCourseAttributeRecordService;
import com.mashang.starmate.service.student.IDrivingCourseAttributeService;
import com.mashang.starmate.service.student.IDrivingLabelService;
import com.mashang.starmate.controller.base.BaseController;
import com.mashang.starmate.common.vo.R;
import com.mashang.starmate.common.page.TableDataInfo;
import com.mashang.starmate.common.utils.SecurityUtils;
import com.mashang.starmate.common.utils.StringUtils;

import lombok.extern.slf4j.Slf4j;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 学员端--课程管理控制器
 * <p>
 * 负责学员端的学习课程体系管理，采用课程->标签->小节三级结构，功能包括：
 * 1. 课程详情查询（含学习进度、人数统计、总时长）
 * 2. 课程下小节内容查询（含前后节导航）
 * 3. 课程列表查询（支持名称模糊搜索，自动填充学习进度等统计数据）
 * 4. 新增/修改/删除学习课程
 * 5. 自动记录用户学习课程的关联关系
 * </p>
 *
 * @author StarMate
 */
@Slf4j
@Tag(name = "学员端--课程管理")
@RestController
@RequestMapping("/drivingCourseAttribute")
public class DrivingCourseAttributeController extends BaseController {

    /**
     * 课程属性服务（课程CRUD、详情查询含统计信息）
     */
    @Autowired
    private IDrivingCourseAttributeService drivingCourseAttributeService;

    /**
     * 课程属性记录服务（用户学习课程关联记录）
     */
    @Autowired
    private IDrivingCourseAttributeRecordService drivingCourseAttributeRecordService;

    /**
     * 学习内容服务（小节内容查询含前后节）
     */
    @Autowired
    private IDrivingContentService drivingContentService;

    /**
     * 标签服务（课程-标签-小节关系校验）
     */
    @Autowired
    private IDrivingLabelService drivingLabelService;

    /**
     * 查询课程详情（含学习进度统计）
     * <p>
     * 接口路径: GET /drivingCourseAttribute/Dtl/{attributeId}
     * 路径参数: attributeId - 课程ID
     * 返回值: R 包含课程详情VO（基本信息和学习进度百分比、总人数、总时长等）
     * 业务逻辑:
     *   1. 查询课程信息和当前用户的学习进度
     *   2. 如果用户首次访问该课程，自动创建学习记录
     *   3. 返回包含学习进度、人数等统计信息的课程详情
     * </p>
     */
    @GetMapping("/Dtl/{attributeId}")
    @Operation(summary = "查询学习资料详情")
    @PreAuthorize("@myExpressionUtil.myAuthority('course:manager')")
    public R selectById(@PathVariable Long attributeId){
        // 查询课程详情（含当前用户学习进度）
        DrivingCourseAttributeVO drivingCourseAttributeVOS = drivingCourseAttributeService.
                selectByCourseId(attributeId, SecurityUtils.getUserId());

        // 检查当前用户是否已有该课程的学习记录
        LambdaQueryWrapper<DrivingCourseAttributeRecord> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(DrivingCourseAttributeRecord::getCourseAttributeId, attributeId);
        lambdaQueryWrapper.eq(DrivingCourseAttributeRecord::getUserId, SecurityUtils.getUserId());
        DrivingCourseAttributeRecord one = drivingCourseAttributeRecordService.getOne(lambdaQueryWrapper);
        System.out.println(one);

        // 如果没有记录，自动创建一条学习记录（首次访问）
        if (one == null) {
            DrivingCourseAttributeRecord record = new DrivingCourseAttributeRecord();
            record.setCourseAttributeId(attributeId);
            record.setUserId(SecurityUtils.getUserId());
            boolean save = drivingCourseAttributeRecordService.save(record);
            if (!save) {
                throw new RuntimeException("插入课程人数记录表失败");
            }
        }

        if (drivingCourseAttributeVOS != null) {
            return R.ok(drivingCourseAttributeVOS);
        } else {
            return R.fail();
        }
    }

    /**
     * 查询课程下的具体小节信息（含前后节导航）
     * <p>
     * 接口路径: GET /drivingCourseAttribute/selectContent/{contentId}
     * 路径参数: contentId - 学习小节ID
     * 返回值: R 包含当前小节详情以及前一节/后一节的ID和标题
     * 业务逻辑: 查询指定小节的详细内容，同时获取前后相邻小节用于导航
     * </p>
     */
    @Operation(summary = "查询课程下的具体小节信息")
    @GetMapping("/selectContent/{contentId}")
    @PreAuthorize("@myExpressionUtil.myAuthority('course:manager')")
    public R selectContent(@PathVariable Long contentId){
        DrivingCourseAndContentVo drivingCourseAndContentVo = drivingContentService.selectContentWithPrevNext(contentId);
        if (drivingCourseAndContentVo != null) {
            return R.ok(drivingCourseAndContentVo);
        } else {
            return R.fail();
        }
    }

    /**
     * 查询课程列表
     * <p>
     * 接口路径: GET /drivingCourseAttribute/list
     * 请求参数: name - 课程名称（可选，模糊搜索）
     * 返回值: TableDataInfo 包含课程列表，每个课程附有学习进度、人数、总时长等统计数据
     * 业务逻辑:
     *   1. 按课程名称模糊搜索课程
     *   2. 遍历每个课程，查询该课程的学习进度百分比、总小节数、学习总人数、总时长
     *   3. 将统计数据填充到每个列表项的VO中
     * </p>
     */
    @Operation(summary = "查询学习资料列表")
    @GetMapping("/list")
    @PreAuthorize("@myExpressionUtil.myAuthority('course:manager')")
    public TableDataInfo<List<DrivingCourseStudentListVo>> list(@Parameter(description = "课程名称") String name){
        // 按课程名称模糊搜索
        LambdaQueryWrapper<DrivingCourseAttribute> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.like(StringUtils.isNotEmpty(name), DrivingCourseAttribute::getAttributeName, name);
        List<DrivingCourseAttribute> list = drivingCourseAttributeService.list(lambdaQueryWrapper);
        List<DrivingCourseStudentListVo> vos = DrivingCourseAttributeMapping.INSTANCE.toList(list);

        // 为每个课程填充学习统计数据
        for (DrivingCourseStudentListVo vo : vos) {
            Integer attributeId = vo.getAttributeId();
            DrivingCourseAttributeVO drivingCourseAttributeVO = drivingCourseAttributeService.
                    selectByCourseId(Long.valueOf(attributeId), SecurityUtils.getUserId());
            // 提取统计数据
            String percentage = drivingCourseAttributeVO.getPercentage();
            String courseCount = drivingCourseAttributeVO.getCourseCount();
            String studyPersonTotal = drivingCourseAttributeVO.getStudyPersonTotal();
            String totalTime = drivingCourseAttributeVO.getTotalTime();
            vo.setPercentage(percentage);
            vo.setCourseCount(courseCount);
            vo.setStudyPersonTotal(studyPersonTotal);
            vo.setTotalTime(totalTime);
        }

        return getDataTable(vos);
    }

    /**
     * 新增学习课程
     * <p>
     * 接口路径: POST /drivingCourseAttribute/save
     * 请求参数: attributeCreate - 课程创建参数
     * 返回值: R 创建结果
     * 业务逻辑: 创建前检查课程名称是否已存在（去重）
     * </p>
     */
    @Operation(summary = "新增学习课程")
    @PostMapping("/save")
    @PreAuthorize("@myExpressionUtil.myAuthority('course:manager')")
    public R insert(@RequestBody DrivingCourseAttributeCreate attributeCreate){
        // 校验课程名称唯一性
        LambdaQueryWrapper<DrivingCourseAttribute> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(DrivingCourseAttribute::getAttributeName, attributeCreate.getAttributeName());
        DrivingCourseAttribute one = drivingCourseAttributeService.getOne(lambdaQueryWrapper);
        if (one != null) {
            throw new RuntimeException("已存在此名称课程");
        }
        boolean save = drivingCourseAttributeService.save(DrivingCourseAttributeMapping.INSTANCE.toCreate(attributeCreate));
        return toR(save);
    }

    /**
     * 修改学习课程
     * <p>
     * 接口路径: PUT /drivingCourseAttribute/update
     * 请求参数: attributeUpdate - 课程更新参数
     * 返回值: R 修改结果
     * 业务逻辑: 修改前检查课程名称是否与其他课程冲突（排除自身）
     * </p>
     */
    @Operation(summary = "修改学习课程")
    @PutMapping("/update")
    @PreAuthorize("@myExpressionUtil.myAuthority('course:manager')")
    public R update(@RequestBody DrivingCourseAttributeUpdate attributeUpdate){
        // 校验修改后的名称是否与其他课程冲突
        LambdaQueryWrapper<DrivingCourseAttribute> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(DrivingCourseAttribute::getAttributeName, attributeUpdate.getAttributeName());
        lambdaQueryWrapper.ne(DrivingCourseAttribute::getAttributeId, attributeUpdate.getAttributeId());
        DrivingCourseAttribute one = drivingCourseAttributeService.getOne(lambdaQueryWrapper);
        if (one != null) {
            throw new RuntimeException("已存在此名称课程");
        }
        boolean save = drivingCourseAttributeService.updateById(DrivingCourseAttributeMapping.INSTANCE.toUpdate(attributeUpdate));
        return toR(save);
    }

    /**
     * 删除学习课程
     * <p>
     * 接口路径: DELETE /drivingCourseAttribute/delete/{attributeId}
     * 路径参数: attributeId - 课程ID
     * 返回值: R 删除结果
     * 业务逻辑: 删除前检查课程下是否存在标签（章），有标签则不允许删除
     * </p>
     */
    @Operation(summary = "删除学习课程")
    @DeleteMapping("/delete/{attributeId}")
    @PreAuthorize("@myExpressionUtil.myAuthority('course:manager')")
    public R delete(@PathVariable Long attributeId){
        // 检查课程下是否存在标签（级联保护）
        LambdaQueryWrapper<DrivingLabel> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(DrivingLabel::getAttributeId, attributeId);
        List<DrivingLabel> list = drivingLabelService.list(lambdaQueryWrapper);
        if (CollectionUtils.isNotEmpty(list)) {
            return R.fail("课程下存在章");
        }
        boolean b = drivingCourseAttributeService.removeById(attributeId);
        return toR(b);
    }

}
