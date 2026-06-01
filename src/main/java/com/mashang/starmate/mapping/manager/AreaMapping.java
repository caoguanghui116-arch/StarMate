package com.mashang.starmate.mapping.manager;

import com.mashang.starmate.domain.entity.Area;
import com.mashang.starmate.domain.vo.manager.AreaListVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface AreaMapping {
    AreaMapping INSTANCE= Mappers.getMapper(AreaMapping.class);

    //查询转响应
    List<AreaListVO> tolist(List<Area>areaList);

}
