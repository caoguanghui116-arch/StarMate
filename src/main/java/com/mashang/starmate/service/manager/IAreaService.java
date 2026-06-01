package com.mashang.starmate.service.manager;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.Area;
import com.mashang.starmate.domain.vo.manager.AreaListVO;

import java.util.List;

public interface IAreaService extends IService<Area> {
    List<AreaListVO> select();
}
