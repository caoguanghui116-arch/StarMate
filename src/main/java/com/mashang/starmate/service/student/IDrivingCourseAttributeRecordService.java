package com.mashang.starmate.service.student;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.DrivingCourseAttributeRecord;

/**
 * 课程属性记录服务接口（学员端）
 *
 * <p>业务领域：学员课程学习过程的属性变更记录</p>
 * <p>主要职责：记录学员在学习课程过程中课程属性的变更历史</p>
 * <p>继承 MyBatis Plus IService 获得通用增删改查能力</p>
 *
 * @author StarMate
 */
public interface IDrivingCourseAttributeRecordService extends IService<DrivingCourseAttributeRecord> {
}
