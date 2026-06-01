package com.mashang.starmate.service.impl.student;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mashang.starmate.domain.entity.DrivingChargeLtem;
import com.mashang.starmate.mapper.student.DrivingChargeLtemMapper;
import com.mashang.starmate.service.student.IDrivingChargeLtemService;
import org.springframework.stereotype.Service;

/**
 * 收费项目管理服务实现（学员端）
 *
 * <p>继承 MyBatis Plus ServiceImpl，自动获得通用CRUD方法</p>
 * <p>当前无自定义业务逻辑，所有操作直接委托给 DrivingChargeLtemMapper</p>
 *
 * @author StarMate
 */
@Service
public class DrivingChargeLtemServiceImpl extends ServiceImpl<DrivingChargeLtemMapper, DrivingChargeLtem>
        implements IDrivingChargeLtemService {


}
