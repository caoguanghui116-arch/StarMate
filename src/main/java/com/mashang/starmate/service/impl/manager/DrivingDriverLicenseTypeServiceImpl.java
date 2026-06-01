package com.mashang.starmate.service.impl.manager;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mashang.starmate.domain.entity.DrivingDriverLicenseType;
import com.mashang.starmate.mapper.manager.DrivingDriverLicenseTypeMapper;
import com.mashang.starmate.service.manager.IDrivingDriverLicenseTypeService;
import org.springframework.stereotype.Service;

/**
 * 驾照类型管理服务实现
 *
 * <p>继承 MyBatis Plus ServiceImpl，自动获得通用CRUD方法</p>
 * <p>当前无自定义业务逻辑，所有操作直接委托给 DrivingDriverLicenseTypeMapper</p>
 *
 * @author StarMate
 */
@Service
public class DrivingDriverLicenseTypeServiceImpl extends ServiceImpl<DrivingDriverLicenseTypeMapper, DrivingDriverLicenseType> implements IDrivingDriverLicenseTypeService {


}
