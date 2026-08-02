
package com.mashang.starmate.controller.student;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.mashang.starmate.domain.entity.DrivingContent;
import com.mashang.starmate.domain.entity.DrivingLabel;
import com.mashang.starmate.domain.param.student.create.DrivingLabelCreate;
import com.mashang.starmate.domain.param.student.update.DrivingLabelUpdate;
import com.mashang.starmate.mapping.student.DrivingLabelMapping;
import com.mashang.starmate.service.student.IDrivingContentService;
import com.mashang.starmate.service.student.IDrivingLabelService;
import com.mashang.starmate.controller.base.BaseController;
import com.mashang.starmate.common.vo.R;

import lombok.extern.slf4j.Slf4j;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 学员端--课程标签管理控制器
 * <p>
 * 负责课程体系中的标签（章/分类）管理，是课程与具体学习小节之间的中间层级。
 * 功能包括：
 * 1. 新增学习标签
 * 2. 修改学习标签信息
 * 3. 删除学习标签（级联保护：标签下存在小节时不允许删除）
 * </p>
 *
 * @author StarMate
 */
@Slf4j
@Tag(name = "学员端--课程标签管理")
@RestController
@RequestMapping("/drivingLabel")
public class DrivingLabelController extends BaseController {

    /**
     * 学习标签服务（标签CRUD操作）
     */
    @Autowired
    private IDrivingLabelService drivingLabelService;

    /**
     * 学习内容服务（用于检查标签下是否存在小节）
     */
    @Autowired
    private IDrivingContentService drivingContentService;

    /**
     * 新增学习标签
     * <p>
     * 接口路径: POST /drivingLabel/save
     * 请求参数: drivingLabelCreate - 标签创建参数（标签名称、所属课程ID等）
     * 返回值: R 创建结果
     * 业务逻辑: 创建前检查标签名称是否已存在（去重）
     * </p>
     */
    @Operation(summary = "新增学习标签")
    @PostMapping("/save")
    @PreAuthorize("@myExpressionUtil.myAuthority('course:manager')")
    public R insert(@RequestBody DrivingLabelCreate drivingLabelCreate){
        // 校验标签名称唯一性
        LambdaQueryWrapper<DrivingLabel> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(DrivingLabel::getLabelName, drivingLabelCreate.getLableName());
        DrivingLabel one = drivingLabelService.getOne(lambdaQueryWrapper);
        if (one != null) {
            throw new RuntimeException("已存在此名称标签");
        }
        boolean save = drivingLabelService.save(DrivingLabelMapping.INSTANCE.toCreate(drivingLabelCreate));
        return toR(save);
    }

    /**
     * 修改学习标签
     * <p>
     * 接口路径: PUT /drivingLabel/update
     * 请求参数: lableUpdate - 标签更新参数
     * 返回值: R 修改结果
     * 业务逻辑: 修改前检查新名称是否与其他标签冲突（排除自身）
     * </p>
     */
    @PreAuthorize("@myExpressionUtil.myAuthority('course:manager')")
    @Operation(summary = "修改学习标签")
    @PutMapping("/update")
    public R update(@RequestBody DrivingLabelUpdate lableUpdate){
        // 校验修改后的名称是否与其他标签冲突
        LambdaQueryWrapper<DrivingLabel> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(DrivingLabel::getLabelName, lableUpdate.getLableName());
        lambdaQueryWrapper.ne(DrivingLabel::getLabelId, lableUpdate.getLableId());
        DrivingLabel one = drivingLabelService.getOne(lambdaQueryWrapper);
        if (one != null) {
            throw new RuntimeException("已存在此名称标签");
        }
        boolean save = drivingLabelService.updateById(DrivingLabelMapping.INSTANCE.toUpdate(lableUpdate));
        return toR(save);
    }

    /**
     * 删除学习标签
     * <p>
     * 接口路径: DELETE /drivingLabel/delete/{lableId}
     * 路径参数: lableId - 标签ID
     * 返回值: R 删除结果
     * 业务逻辑: 删除前检查标签下是否存在小节，存在小节则不允许删除（级联保护）
     * </p>
     */
    @PreAuthorize("@myExpressionUtil.myAuthority('course:manager')")
    @Operation(summary = "删除学习标签")
    @DeleteMapping("/delete/{lableId}")
    public R delete(@PathVariable Long lableId){
        // 检查标签下是否存在小节（防止孤儿数据）
        LambdaQueryWrapper<DrivingContent> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(DrivingContent::getLabelId, lableId);
        List<DrivingContent> drivingContent = drivingContentService.list(lambdaQueryWrapper);
        if (CollectionUtils.isNotEmpty(drivingContent)) {
            return R.fail("此章之下存在小节");
        }
        boolean b = drivingLabelService.removeById(lableId);
        return toR(b);
    }

}
