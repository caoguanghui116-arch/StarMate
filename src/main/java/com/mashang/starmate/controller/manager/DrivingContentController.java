
package com.mashang.starmate.controller.manager;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.mashang.starmate.domain.entity.DrivingContent;
import com.mashang.starmate.domain.param.student.create.DrivingContentCreate;
import com.mashang.starmate.domain.param.student.update.DrivingContentUpdate;
import com.mashang.starmate.mapping.student.DrivingContentMapping;
import com.mashang.starmate.service.student.IDrivingContentService;
import com.mashang.starmate.controller.base.BaseController;
import com.mashang.starmate.common.vo.R;

import lombok.extern.slf4j.Slf4j;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

/**
 * 学员端--学习小节管理控制器
 * <p>
 * 负责课程标签下具体学习小节的维护管理，是课程体系最细粒度的内容单元。
 * 功能包括：
 * 1. 新增学习小节（关联标签和具体内容）
 * 2. 修改学习小节信息
 * 3. 删除学习小节
 * </p>
 *
 * @author StarMate
 */
@Slf4j
@Tag(name = "管理端--学习小节管理")
@RestController
@RequestMapping("/drivingContent")
public class DrivingContentController extends BaseController {

    /**
     * 学习内容服务（小节CRUD操作）
     */
    @Autowired
    private IDrivingContentService drivingContentService;

    /**
     * 新增学习小节
     * <p>
     * 接口路径: POST /drivingContent/save
     * 请求参数: create - 小节创建参数（小节名称、所属标签ID、内容文本/URL等）
     * 返回值: R 创建结果
     * </p>
     */
    @Operation(summary = "新增学习小节")
    @PostMapping("/save")
    @PreAuthorize("@myExpressionUtil.myAuthority('course:manager')")
    public R insert(@RequestBody DrivingContentCreate create){
        int i = drivingContentService.insertContent(create);
        return toR(i);
    }

    /**
     * 修改学习小节
     * <p>
     * 接口路径: PUT /drivingContent/update
     * 请求参数: drivingContentUpdate - 小节更新参数
     * 返回值: R 修改结果
     * 业务逻辑: 修改前检查新名称是否与其他小节冲突（排除自身）
     * </p>
     */
    @PreAuthorize("@myExpressionUtil.myAuthority('course:manager')")
    @Operation(summary = "修改学习小节")
    @PutMapping("/update")
    public R update(@RequestBody DrivingContentUpdate drivingContentUpdate){
        // 校验小节名称是否与其他记录冲突
        LambdaQueryWrapper<DrivingContent> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(DrivingContent::getContectName, drivingContentUpdate.getContectName());
        lambdaQueryWrapper.ne(DrivingContent::getContentId, drivingContentUpdate.getContentId());
        DrivingContent one = drivingContentService.getOne(lambdaQueryWrapper);
        if (one != null) {
            throw new RuntimeException("已存在此名称小节");
        }
        boolean save = drivingContentService.updateById(DrivingContentMapping.INSTANCE.toUpdate(drivingContentUpdate));
        return toR(save);
    }

    /**
     * 删除学习小节
     * <p>
     * 接口路径: DELETE /drivingContent/delete/{contentId}
     * 路径参数: contentId - 小节ID
     * 返回值: R 删除结果
     * </p>
     */
    @PreAuthorize("@myExpressionUtil.myAuthority('course:manager')")
    @Operation(summary = "删除学习小节")
    @DeleteMapping("/delete/{contentId}")
    public R delete(@PathVariable Long contentId){
        boolean b = drivingContentService.removeById(contentId);
        return toR(b);
    }

}
