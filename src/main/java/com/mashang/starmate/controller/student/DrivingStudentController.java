
package com.mashang.starmate.controller.student;

import com.mashang.starmate.domain.entity.DrivingStudent;

import com.mashang.starmate.domain.param.student.update.DrivingStudentUpdate;

import com.mashang.starmate.domain.vo.student.DrivingStudentDtlVo;

import com.mashang.starmate.mapping.student.DrivingStudentMapping;

import com.mashang.starmate.service.student.IDrivingStudentService;

import com.ruoyi.common.core.controller.BaseController;

import com.ruoyi.common.core.domain.R;

import com.ruoyi.common.utils.SecurityUtils;

import lombok.extern.slf4j.Slf4j;

import io.swagger.annotations.Api;

import io.swagger.annotations.ApiOperation;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;


@Slf4j
@Api(tags = "学生端--个人信息")


@RestController

@RequestMapping("/drivingStudent")

public class DrivingStudentController extends BaseController {

    @Autowired

    private IDrivingStudentService drivingStudentService;

    @ApiOperation("查询个人信息详情")

    @GetMapping("/list/{studentId}")

    public R select(@PathVariable Long studentId){

        DrivingStudentDtlVo drivingStudentDtlVo = drivingStudentService.selectById(studentId);

        String selectMail = drivingStudentService.selectMail(SecurityUtils.getUserId());

        drivingStudentDtlVo.setEmail(selectMail);

        return R.ok(drivingStudentDtlVo);

    }

    @ApiOperation("修改个人信息")

    @PutMapping("/update")

    public  R update(@RequestBody DrivingStudentUpdate drivingStudentUpdate){

        DrivingStudent update = DrivingStudentMapping.INSTANCE.toUpdtae(drivingStudentUpdate);

        boolean b = drivingStudentService.updateById(update);

        return toR(b);

    }

//    @ApiOperation("学员修改头像")

//    @PostMapping(value = "/updateAvatar")

//    public R updateAvatar(

//            @ApiParam(value = "学员ID", required = true)

//            @RequestParam("studentId") Long studentId,

//

//            @ApiParam(value = "头像文件", required = true)

//            @RequestPart("file") String file

//    ) throws IOException {

//        if (file.isEmpty()) {

//            return R.fail("头像文件不能为空");

//        }

//        String avatarUrl = drivingStudentService.updateAvatar(studentId, file);

//        return R.ok("头像修改成功", avatarUrl);

//    }

}