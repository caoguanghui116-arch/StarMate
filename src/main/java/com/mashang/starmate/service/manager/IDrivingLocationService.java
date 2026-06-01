package com.mashang.starmate.service.manager;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.DrivingLocation;
import com.mashang.starmate.domain.vo.manager.DrivingLocationListVo;

public interface IDrivingLocationService extends IService<DrivingLocation> {

    Page<DrivingLocationListVo> query(Page<DrivingLocationListVo> page, LambdaQueryWrapper<DrivingLocation> lambdaQueryWrapper);

}
