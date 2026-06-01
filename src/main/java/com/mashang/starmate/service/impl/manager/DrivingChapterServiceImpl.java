package com.mashang.starmate.service.impl.manager;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mashang.starmate.domain.entity.DrivingChapter;
import com.mashang.starmate.mapper.manager.DrivingChapterMapper;
import com.mashang.starmate.service.manager.IDrivingChapterService;
import org.springframework.stereotype.Service;

/**
 * 章节管理服务实现
 *
 * <p>继承 MyBatis Plus ServiceImpl，自动获得 save、update、remove、list、page 等通用CRUD方法</p>
 * <p>当前无自定义业务逻辑，所有操作直接委托给 DrivingChapterMapper</p>
 *
 * @author StarMate
 */
@Service
public class DrivingChapterServiceImpl extends ServiceImpl<DrivingChapterMapper, DrivingChapter> implements IDrivingChapterService {
}
