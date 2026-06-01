package com.mashang.starmate.service.manager;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.DrivingDriverLicenseType;

/**
 * 驾照类型管理服务接口
 *
 * <p>业务领域：驾驶证类型配置</p>
 * <p>主要职责：管理驾校支持的驾照类型（如C1、C2等），提供基础数据查询和配置能力</p>
 * <p>继承 MyBatis Plus IService 获得通用增删改查能力</p>
 *
 * @author StarMate
 */
public interface IDrivingDriverLicenseTypeService extends IService<DrivingDriverLicenseType> {

}
