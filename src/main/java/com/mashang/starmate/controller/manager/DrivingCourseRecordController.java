
package com.mashang.starmate.controller.manager;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.mashang.starmate.domain.entity.DrivingCourseRecord;
import com.mashang.starmate.domain.entity.DrivingStudent;
import com.mashang.starmate.domain.param.student.update.DrivingCourseRecordQuery;
import com.mashang.starmate.service.student.IDrivingAttributeUseridService;
import com.mashang.starmate.service.student.IDrivingContentService;
import com.mashang.starmate.service.student.IDrivingCourseRecordService;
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
 * 学员端--学习记录管理控制器
 * <p>
 * 负责学员学习进度和观看时长的记录管理，功能包括：
 * 1. 新增学习记录（首次观看某小节时创建）
 * 2. 更新观看时长（学员学习过程中实时更新已观看时长）
 * </p>
 *
 * @author StarMate
 */
@Slf4j
@Tag(name = "学生学习记录管理")
@RestController
@RequestMapping("/drivingCourseRecord")
public class DrivingCourseRecordController extends BaseController {

    /**
     * 课程学习记录服务（学习记录CRUD）
     */
    @Autowired
    private IDrivingCourseRecordService drivingCourseRecordService;

    /**
     * 学习内容服务（小节内容查询）
     */
    @Autowired
    private IDrivingContentService drivingContentService;

    /**
     * 学员服务（学员信息查询）
     */
    @Autowired
    private IDrivingStudentService drivingStudentService;

    /**
     * 课程属性用户关联服务
     */
    @Autowired
    private IDrivingAttributeUseridService drivingAttributeUseridService;

    /**
     * 新增学习记录（首次观看小节）
     * <p>
     * 接口路径: POST /drivingCourseRecord/CourseRecord/save
     * 请求参数: ContentId - 要学习的小节内容ID
     * 返回值: R 创建结果
     * 业务逻辑:
     *   1. 校验当前用户是否已有该小节的学习记录（防止重复创建）
     *   2. 查询当前用户对应的学员ID
     *   3. 如果无记录，创建新记录（初始状态为2=学习中，初始时长为0）
     *   4. 如果已有记录，返回提示
     * </p>
     */
    @Operation(summary = "新增学习记录")
    @PostMapping("/CourseRecord/save")
    @PreAuthorize("@myExpressionUtil.myAuthority('learn:manager')")
    public R saveRecord(@RequestParam Long ContentId){
        // 检查是否已存在该小节的学习记录
        LambdaQueryWrapper<DrivingCourseRecord> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.eq(DrivingCourseRecord::getUserId, SecurityUtils.getUserId());
        lambdaQueryWrapper.eq(DrivingCourseRecord::getContentId, ContentId);
        DrivingCourseRecord one = drivingCourseRecordService.getOne(lambdaQueryWrapper);

        // 查询当前用户对应的学员信息
        LambdaQueryWrapper<DrivingStudent> studentLambdaQueryWrapper = new LambdaQueryWrapper<>();
        studentLambdaQueryWrapper.eq(DrivingStudent::getUserId, SecurityUtils.getUserId());
        DrivingStudent Student = drivingStudentService.getOne(studentLambdaQueryWrapper);

        // 如果没有记录，创建新的学习记录
        if (one == null) {
            DrivingCourseRecord drivingCourseRecord = new DrivingCourseRecord();
            drivingCourseRecord.setContentId(ContentId);
            drivingCourseRecord.setStatus("2");           // 状态: 学习中
            drivingCourseRecord.setDelFlag("0");           // 未删除
            drivingCourseRecord.setFinishedHours("0");     // 初始观看时长为0
            drivingCourseRecord.setUserId(SecurityUtils.getUserId());
            drivingCourseRecord.setStudentId(Student.getStudentId());
            boolean save = drivingCourseRecordService.save(drivingCourseRecord);
            return toR(save);
        }

        return R.fail("已经有观看记录了");
    }

    /**
     * 更新观看时长
     * <p>
     * 接口路径: PUT /drivingCourseRecord/CourseRecord/update
     * 请求参数: drivingCourseRecordQuery - 包含当前观看时长等信息
     * 返回值: R 更新结果
     * 业务逻辑: 实时更新学员对某小节的已观看时长，用于学习进度计算
     * </p>
     */
    @Operation(summary = "更新观看时长")
    @PutMapping("/CourseRecord/update")
    @PreAuthorize("@myExpressionUtil.myAuthority('learn:manager')")
    public R updateRecord(@RequestBody DrivingCourseRecordQuery drivingCourseRecordQuery){
        int i = drivingCourseRecordService.updateRecord(drivingCourseRecordQuery);
        return toR(i);
    }

}
