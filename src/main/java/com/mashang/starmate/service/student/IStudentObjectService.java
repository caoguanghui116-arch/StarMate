package com.mashang.starmate.service.student;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.DrivingStudentObject;

/**
 * 学员-科目关系服务接口（学员端）
 *
 * <p>业务领域：学员与考试科目的关联管理</p>
 * <p>主要职责：管理学员报名的考试科目关系（科目一、科目二、科目三、科目四）</p>
 * <p>继承 MyBatis Plus IService 获得通用增删改查能力</p>
 *
 * @author StarMate
 */
public interface IStudentObjectService extends IService<DrivingStudentObject> {
}
