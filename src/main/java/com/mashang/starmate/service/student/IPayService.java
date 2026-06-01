package com.mashang.starmate.service.student;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.DrivingPay;

/**
 * 支付记录服务接口（学员端）
 *
 * <p>业务领域：学员缴费支付记录管理</p>
 * <p>主要职责：管理学员的支付记录数据，包括学费缴纳、补考费等各类支付</p>
 * <p>继承 MyBatis Plus IService 获得通用增删改查能力</p>
 *
 * @author StarMate
 */
public interface IPayService extends IService<DrivingPay> {
}
