package com.mashang.starmate.service.impl.manager;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mashang.starmate.domain.entity.Area;
import com.mashang.starmate.domain.vo.manager.AreaListVO;
import com.mashang.starmate.mapper.manager.AreaMapper;
import com.mashang.starmate.service.manager.IAreaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 地区管理服务实现
 *
 * <p>实现思路：直接委托 AreaMapper 执行 SQL 查询，返回完整的地区列表</p>
 *
 * @author StarMate
 */
@Service
public class AreaServiceImpl extends ServiceImpl<AreaMapper, Area> implements IAreaService {

    /** 地区数据访问层，执行自定义 SQL 查询 */
    @Autowired
    private AreaMapper areaMapper;

    /**
     * 查询所有地区列表
     *
     * @return 地区信息列表
     */
    @Override
    public List<AreaListVO> select() {
        return areaMapper.select();
    }
}
