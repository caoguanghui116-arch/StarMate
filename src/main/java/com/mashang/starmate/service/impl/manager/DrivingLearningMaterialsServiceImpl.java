package com.mashang.starmate.service.impl.manager;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mashang.starmate.domain.entity.DrivingLearningMaterials;
import com.mashang.starmate.mapper.manager.DrivingLearningMaterialsMapper;
import com.mashang.starmate.service.manager.IDrivingLearningMaterialsService;
import org.springframework.stereotype.Service;

/**
 * 学习资料管理服务实现
 *
 * <p>继承 MyBatis Plus ServiceImpl，自动获得通用CRUD方法</p>
 * <p>当前无自定义业务逻辑，所有操作直接委托给 DrivingLearningMaterialsMapper</p>
 *
 * @author StarMate
 */
@Service
public class DrivingLearningMaterialsServiceImpl extends ServiceImpl<DrivingLearningMaterialsMapper, DrivingLearningMaterials> implements IDrivingLearningMaterialsService {
}
