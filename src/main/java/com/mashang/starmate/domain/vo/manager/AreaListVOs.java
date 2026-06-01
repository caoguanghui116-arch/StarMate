package com.mashang.starmate.domain.vo.manager;

import lombok.Data;

/**
 * 地区列表VO（多地区版本）
 * <p>
 * 用于管理端返回多个地区的下拉列表数据，与AreaListVO结构一致，
 * 通常用于需要返回地区父子级联选择数据的接口。
 * 对应接口：管理端-地区查询-获取多级地区列表。
 * </p>
 *
 * @author StarMate
 */
@Data
public class AreaListVOs {

    /** 地区唯一标识ID */
    private Long id;

    /** 地区名称（如：北京市、朝阳区等） */
    private String name;
}
