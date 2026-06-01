package com.mashang.starmate.service.manager;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.DrivingCar;
import com.mashang.starmate.domain.param.manager.create.DrivingCarCreate;
import com.mashang.starmate.domain.param.manager.query.DrivingCarQuery;
import com.mashang.starmate.domain.param.manager.update.DrivingCarUpdate;
import com.mashang.starmate.domain.vo.manager.DrivingCarListVo;
import com.mashang.starmate.domain.vo.manager.DrivingCarListVo1;
import com.mashang.starmate.domain.vo.manager.DrivingPayRecordVo;
import com.ruoyi.common.core.page.PageQuery;

import java.util.Map;

public interface IDrivingCarService extends IService<DrivingCar> {
    Page<DrivingCarListVo> getDrivingCarByPage(Page<DrivingCarListVo> page);
    Page<DrivingCar> selectList(DrivingCarQuery drivingCarQuery, PageQuery pageQuery);
    DrivingCarListVo insertCar(DrivingCarCreate drivingCarCreate);
    DrivingCarListVo updateCar(DrivingCarUpdate drivingCarUpdate);
    Page<DrivingPayRecordVo> getCarPay(Long carId,Page<DrivingPayRecordVo> page);
    Map<String,Object> getCarStats();
    DrivingCarListVo1 getOneCar(Long carId);


}
