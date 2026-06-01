package com.mashang.starmate.service.manager;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.DrivingChapter;

/**
 * 章节管理服务接口
 *
 * <p>业务领域：课程章节管理</p>
 * <p>主要职责：提供章节实体的基础CRUD操作，章节是课程学习体系中的层级组织单位</p>
 * <p>继承 MyBatis Plus IService 获得通用增删改查能力</p>
 *
 * @author StarMate
 */
public interface IDrivingChapterService extends IService<DrivingChapter> {
}
