package com.mashang.starmate.service.impl.student;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mashang.starmate.domain.entity.DrivingPay;
import com.mashang.starmate.mapper.student.PayMapper;
import com.mashang.starmate.service.student.IPayService;
import org.springframework.stereotype.Service;

/**
 * 支付记录服务实现（学员端）
 *
 * <p>继承 MyBatis Plus ServiceImpl，自动获得通用CRUD方法</p>
 * <p>当前无自定义业务逻辑，所有操作直接委托给 PayMapper</p>
 *
 * @author StarMate
 */
@Service
public class PayServiceImpl extends ServiceImpl<PayMapper, DrivingPay> implements IPayService {
}
