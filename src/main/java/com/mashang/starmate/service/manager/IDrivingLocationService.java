package com.mashang.starmate.service.manager;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.DrivingLocation;
import com.mashang.starmate.domain.vo.manager.DrivingLocationListVo;

/**
 * 场地位置管理服务接口
 *
 * <p>业务领域：驾校训练场地与位置管理</p>
 * <p>主要职责：</p>
 * <ul>
 *   <li>管理驾校训练场地的位置信息</li>
 *   <li>支持分页查询和条件筛选（通过 LambdaQueryWrapper 动态组装查询条件）</li>
 * </ul>
 *
 * @author StarMate
 */
public interface IDrivingLocationService extends IService<DrivingLocation> {

    /**
     * 分页查询场地位置列表
     * <p>支持通过 LambdaQueryWrapper 传递动态条件，如按场地类型、状态筛选</p>
     *
     * @param page               分页参数
     * @param lambdaQueryWrapper 动态查询条件
     * @return 场地位置列表分页结果（含场地类型名称、状态名称等字典翻译后的信息）
     */
    Page<DrivingLocationListVo> query(Page<DrivingLocationListVo> page, LambdaQueryWrapper<DrivingLocation> lambdaQueryWrapper);

}
