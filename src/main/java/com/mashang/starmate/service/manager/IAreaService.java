package com.mashang.starmate.service.manager;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.Area;
import com.mashang.starmate.domain.vo.manager.AreaListVO;

import java.util.List;

/**
 * 地区管理服务接口
 *
 * <p>业务领域：地域信息管理</p>
 * <p>主要职责：提供地区基础数据的查询功能，供前端下拉选择等场景使用</p>
 *
 * @author StarMate
 */
public interface IAreaService extends IService<Area> {

    /**
     * 查询所有地区列表
     *
     * @return 地区信息列表，包含地区ID、名称等基础信息
     */
    List<AreaListVO> select();
}
