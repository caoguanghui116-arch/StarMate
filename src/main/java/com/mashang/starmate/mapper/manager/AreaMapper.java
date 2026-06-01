package com.mashang.starmate.mapper.manager;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.mashang.starmate.domain.entity.Area;
import com.mashang.starmate.domain.vo.manager.AreaListVO;

import java.util.List;

public interface AreaMapper extends BaseMapper<Area> {
    List<AreaListVO> select();
}
