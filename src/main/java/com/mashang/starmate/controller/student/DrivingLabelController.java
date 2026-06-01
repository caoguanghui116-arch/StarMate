
package com.mashang.starmate.controller.student;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;

import com.mashang.starmate.domain.entity.DrivingContent;

import com.mashang.starmate.domain.entity.DrivingLabel;

import com.mashang.starmate.domain.param.student.create.DrivingLabelCreate;

import com.mashang.starmate.domain.param.student.update.DrivingLabelUpdate;

import com.mashang.starmate.mapping.student.DrivingLabelMapping;

import com.mashang.starmate.service.student.IDrivingContentService;

import com.mashang.starmate.service.student.IDrivingLabelService;

import com.ruoyi.common.core.controller.BaseController;

import com.ruoyi.common.core.domain.R;

import lombok.extern.slf4j.Slf4j;

import io.swagger.annotations.Api;

import io.swagger.annotations.ApiOperation;

import org.apache.commons.collections4.CollectionUtils;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.List;


@Slf4j
@Api(tags = "学员端--课程标签管理")


@RestController

@RequestMapping("/drivingLabel")

public class DrivingLabelController extends BaseController {

    @Autowired

    private IDrivingLabelService drivingLabelService;

    @Autowired

    private IDrivingContentService drivingContentService;

    @ApiOperation("新增学习标签")

    @PostMapping("/save")

    public R insert(@RequestBody DrivingLabelCreate drivingLabelCreate){

        LambdaQueryWrapper<DrivingLabel> lambdaQueryWrapper=new LambdaQueryWrapper<>();

        lambdaQueryWrapper.eq(DrivingLabel::getLabelName,drivingLabelCreate.getLabelName());

        DrivingLabel one = drivingLabelService.getOne(lambdaQueryWrapper);

        if (one!=null) {

            throw new RuntimeException("已存在此名称标签");

        }

        boolean save = drivingLabelService.save(DrivingLabelMapping.INSTANCE.toCreate(drivingLabelCreate));

        return toR(save);

    }

    @ApiOperation("修改学习标签")

    @PutMapping("/update")

    public R update(@RequestBody DrivingLabelUpdate lableUpdate){

        LambdaQueryWrapper<DrivingLabel> lambdaQueryWrapper=new LambdaQueryWrapper<>();

        lambdaQueryWrapper.eq(DrivingLabel::getLabelName,lableUpdate.getLabelName());

        lambdaQueryWrapper.ne(DrivingLabel::getLabelId,lableUpdate.getLabelId());

        DrivingLabel one = drivingLabelService.getOne(lambdaQueryWrapper);

        if (one!=null) {

            throw new RuntimeException("已存在此名称标签");

        }

        boolean save = drivingLabelService.updateById(DrivingLabelMapping.INSTANCE.toUpdate(lableUpdate));

        return toR(save);

    }

    @ApiOperation("删除学习标签")

    @DeleteMapping("/delete/{lableId}")

    public R delete(@PathVariable Long lableId){

        LambdaQueryWrapper<DrivingContent>lambdaQueryWrapper=new LambdaQueryWrapper<>();

        lambdaQueryWrapper.eq(DrivingContent::getLabelId,lableId);

        List<DrivingContent> drivingContent = drivingContentService.list(lambdaQueryWrapper);

        if (CollectionUtils.isNotEmpty(drivingContent)){return R.fail("此章之下存在小节");}

        boolean b = drivingLabelService.removeById(lableId);

        return toR(b);

    }

}
