package com.mashang.starmate.service.manager;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.DrivingLearningMaterials;

/**
 * 学习资料管理服务接口
 *
 * <p>业务领域：驾校学习资料管理</p>
 * <p>主要职责：管理驾校提供给学员的学习教材、视频资料等基础数据</p>
 * <p>继承 MyBatis Plus IService 获得通用增删改查能力</p>
 *
 * @author StarMate
 */
public interface IDrivingLearningMaterialsService extends IService<DrivingLearningMaterials> {
}
