package com.mashang.starmate.service.impl.student;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mashang.starmate.domain.entity.DrivingRating;
import com.mashang.starmate.mapper.student.RatingMapper;
import com.mashang.starmate.service.student.IRatingService;
import org.springframework.stereotype.Service;

@Service
public class RatingServiceImpl extends ServiceImpl<RatingMapper, DrivingRating> implements IRatingService {
}
