package com.mashang.starmate.service.impl.student;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mashang.starmate.domain.entity.DrivingCar;
import com.mashang.starmate.mapper.student.CarMapper;
import com.mashang.starmate.service.student.ICarService;
import org.springframework.stereotype.Service;

@Service
public class CarServiceImpl extends ServiceImpl<CarMapper, DrivingCar
        > implements ICarService {
}
