
package com.mashang.starmate.controller.student;

import com.mashang.starmate.domain.entity.DrivingStudent;
import com.mashang.starmate.domain.param.student.update.DrivingStudentUpdate;
import com.mashang.starmate.domain.vo.student.DrivingStudentDtlVo;
import com.mashang.starmate.mapping.student.DrivingStudentMapping;
import com.mashang.starmate.service.student.IDrivingStudentService;
import com.mashang.starmate.controller.base.BaseController;
import com.mashang.starmate.common.vo.R;
import com.mashang.starmate.common.utils.SecurityUtils;

import lombok.extern.slf4j.Slf4j;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

/**
 * 学员端--个人信息管理控制器
 * <p>
 * 负责学员个人信息的查看和修改功能，是学员端个人中心的核心模块。
 * 功能包括：
 * 1. 查询个人信息详情（含邮箱等敏感信息）
 * 2. 修改个人信息（姓名、手机号等）
 * </p>
 *
 * @author StarMate
 */
@Slf4j
@Tag(name = "学生端--个人信息")
@RestController
@RequestMapping("/drivingStudent")
public class DrivingStudentController extends BaseController {

    /**
     * 学员服务（学员信息查询和更新）
     */
    @Autowired
    private IDrivingStudentService drivingStudentService;

    /**
     * 查询个人信息详情
     * <p>
     * 接口路径: GET /drivingStudent/list/{studentId}
     * 路径参数: studentId - 学员ID
     * 返回值: R 包含学员详情VO（含邮箱信息）
     * 业务逻辑:
     *   1. 根据学员ID查询基本个人信息
     *   2. 通过当前登录用户ID查询关联的邮箱地址并填充
     * </p>
     */
    @Operation(summary = "查询个人信息详情")
    @GetMapping("/list/{studentId}")
    @PreAuthorize("@myExpressionUtil.myAuthority('person:manager')")
    public R select(@PathVariable Long studentId){
        DrivingStudentDtlVo drivingStudentDtlVo = drivingStudentService.selectById(studentId);
        // 补充邮箱信息（通过用户ID查询关联邮箱）
        String selectMail = drivingStudentService.selectMail(SecurityUtils.getUserId());
        drivingStudentDtlVo.setEmail(selectMail);
        return R.ok(drivingStudentDtlVo);
    }

    /**
     * 修改个人信息
     * <p>
     * 接口路径: PUT /drivingStudent/update
     * 请求参数: drivingStudentUpdate - 学员信息更新参数
     * 返回值: R 修改结果
     * </p>
     */
    @Operation(summary = "修改个人信息")
    @PutMapping("/update")
    @PreAuthorize("@myExpressionUtil.myAuthority('person:manager')")
    public R update(@RequestBody DrivingStudentUpdate drivingStudentUpdate){
        DrivingStudent update = DrivingStudentMapping.INSTANCE.toUpdtae(drivingStudentUpdate);
        boolean b = drivingStudentService.updateById(update);
        return toR(b);
    }

}
