package com.mashang.starmate.service.student;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.DrivingChargeLtem;

/**
 * 收费项目管理服务接口（学员端）
 *
 * <p>业务领域：驾校收费标准配置</p>
 * <p>主要职责：管理收费项目的基础数据（如学费、补考费、材料费等）</p>
 * <p>继承 MyBatis Plus IService 获得通用增删改查能力</p>
 *
 * @author StarMate
 */
public interface IDrivingChargeLtemService extends IService<DrivingChargeLtem> {
}
