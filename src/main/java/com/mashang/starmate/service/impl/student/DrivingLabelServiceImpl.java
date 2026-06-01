package com.mashang.starmate.service.impl.student;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mashang.starmate.domain.entity.DrivingLabel;
import com.mashang.starmate.mapper.student.DrivingLabelMapper;
import com.mashang.starmate.service.student.IDrivingLabelService;
import org.springframework.stereotype.Service;

/**
 * 标签管理服务实现（学员端）
 *
 * <p>继承 MyBatis Plus ServiceImpl，自动获得通用CRUD方法</p>
 * <p>当前无自定义业务逻辑，所有操作直接委托给 DrivingLabelMapper</p>
 *
 * @author StarMate
 */
@Service
public class DrivingLabelServiceImpl extends ServiceImpl<DrivingLabelMapper, DrivingLabel> implements IDrivingLabelService {
}
