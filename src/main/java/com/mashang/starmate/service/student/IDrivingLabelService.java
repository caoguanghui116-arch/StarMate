package com.mashang.starmate.service.student;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.DrivingLabel;

/**
 * 标签管理服务接口（学员端）
 *
 * <p>业务领域：课程标签分类管理</p>
 * <p>主要职责：管理课程体系中的标签分类（课程下的第二层级组织单位，介于课程属性和小节之间）</p>
 * <p>继承 MyBatis Plus IService 获得通用增删改查能力</p>
 *
 * @author StarMate
 */
public interface IDrivingLabelService extends IService<DrivingLabel> {
}
