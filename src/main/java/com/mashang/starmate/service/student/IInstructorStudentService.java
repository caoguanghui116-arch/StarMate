package com.mashang.starmate.service.student;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.DrivingInstructorStudent;

/**
 * 教练-学员关系服务接口（学员端）
 *
 * <p>业务领域：教练与学员的关联关系管理</p>
 * <p>主要职责：管理教练和学员的多对多关系（一个学员可以有多位教练对应不同科目）</p>
 * <p>继承 MyBatis Plus IService 获得通用增删改查能力</p>
 *
 * @author StarMate
 */
public interface IInstructorStudentService extends IService<DrivingInstructorStudent> {
}
