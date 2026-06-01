package com.mashang.starmate.service.impl.student;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mashang.starmate.domain.entity.DrivingPay;
import com.mashang.starmate.mapper.student.PayMapper;
import com.mashang.starmate.service.student.IPayService;
import org.springframework.stereotype.Service;

@Service
public class PayServiceImpl extends ServiceImpl<PayMapper, DrivingPay> implements IPayService {
}
