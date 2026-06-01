package com.mashang.starmate.service.student;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.DrivingRating;

/**
 * 评价服务接口（学员端）
 *
 * <p>业务领域：学员对教练的评价管理</p>
 * <p>主要职责：管理学员对教练的评分和评价内容</p>
 * <p>继承 MyBatis Plus IService 获得通用增删改查能力</p>
 *
 * @author StarMate
 */
public interface IRatingService extends IService<DrivingRating> {
}
