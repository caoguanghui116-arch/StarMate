package com.mashang.starmate.service.student;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.DrivingCar;

/**
 * 教练车辆服务接口（学员端）
 *
 * <p>业务领域：学员端车辆信息查询</p>
 * <p>主要职责：提供车辆基础数据的查询能力</p>
 * <p>继承 MyBatis Plus IService 获得通用增删改查能力</p>
 *
 * @author StarMate
 */
public interface ICarService extends IService<DrivingCar> {
}
