
package com.mashang.starmate.controller.student;

import com.mashang.starmate.domain.param.student.create.AddRating;
import com.mashang.starmate.domain.vo.student.ContactInstructorVo;
import com.mashang.starmate.domain.vo.student.MyAppointmentDtlVo;
import com.mashang.starmate.service.manager.IAppointmentService;
import com.mashang.starmate.service.manager.IDrivingLocationService;
import com.mashang.starmate.controller.base.BaseController;
import com.mashang.starmate.common.vo.R;

import lombok.extern.slf4j.Slf4j;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 学员端--我的预约控制器
 * <p>
 * 负责学员个人预约的查看和管理功能，包括：
 * 1. 查看所有预约列表（可按状态筛选）
 * 2. 查看预约关联的教练联系方式
 * 3. 取消预约
 * 4. 完成学习后对教练进行评价打分
 * </p>
 *
 * @author StarMate
 */
@Slf4j
@Tag(name = "学员端--我的预约")
@RestController
@RequestMapping("/appointment")
public class MyAppointmentController extends BaseController {

    /**
     * 预约服务（预约CRUD、状态变更、教练联系信息查询）
     */
    @Autowired
    private IAppointmentService appointmentService;

    /**
     * 地点服务（训练场地信息查询）
     */
    @Autowired
    private IDrivingLocationService locationService;

    /**
     * 查询学员所有预约
     * <p>
     * 接口路径: GET /appointment/my/all
     * 请求参数: status - 预约状态筛选（可选，不传则查询所有）
     * 返回值: R 包含预约详情列表（含教练信息、时间地点等）
     * 业务逻辑: 根据当前登录用户查询其所有预约记录，支持按状态过滤
     * </p>
     */
    @Operation(summary = "查询我所有预约")
    @GetMapping("my/all")
    @PreAuthorize("@myExpressionUtil.myAuthority('manager:manager')")
    public R<List<MyAppointmentDtlVo>> getMyAllAppointment(String status){
        return R.ok(appointmentService.myAllAppointment(status));
    }

    /**
     * 查看预约关联的教练联系方式
     * <p>
     * 接口路径: GET /appointment/contact/instructor/{appointmentId}
     * 路径参数: appointmentId - 预约ID
     * 返回值: R 包含教练联系方式VO（电话、姓名等）
     * </p>
     */
    @Operation(summary = "联系教练")
    @GetMapping("/contact/instructor/{appointmentId}")
    @Parameter(name = "appointmentId", description = "预约id")
    @PreAuthorize("@myExpressionUtil.myAuthority('manager:manager')")
    public R<ContactInstructorVo> getContactInstructor(@PathVariable Long appointmentId){
        return R.ok(appointmentService.getContactInstructor(appointmentId));
    }

    /**
     * 取消预约
     * <p>
     * 接口路径: DELETE /appointment/{appointmentId}
     * 路径参数: appointmentId - 预约ID
     * 返回值: R 取消结果
     * 业务逻辑: 将指定预约的状态更新为"已取消"
     * </p>
     */
    @Operation(summary = "取消预约")
    @DeleteMapping("/{appointmentId}")
    @Parameter(name = "appointmentId", description = "预约id")
    @PreAuthorize("@myExpressionUtil.myAuthority('manager:manager')")
    public R deleteAppointment(@PathVariable Long appointmentId) {
        return toR(appointmentService.deleteAppointment(appointmentId));
    }

    /**
     * 评价教练（学习完成后对教练打分和评论）
     * <p>
     * 接口路径: POST /appointment/create/rating
     * 请求参数: addRating - 评价内容（教练ID、评分星级、评论文本等）
     * 返回值: R 评价结果
     * </p>
     */
    @Operation(summary = "评价教练")
    @PostMapping("/create/rating")
    @PreAuthorize("@myExpressionUtil.myAuthority('manager:manager')")
    public R createRating(@RequestBody @Validated AddRating addRating) {
        return toR(appointmentService.createRating(addRating));
    }

}
