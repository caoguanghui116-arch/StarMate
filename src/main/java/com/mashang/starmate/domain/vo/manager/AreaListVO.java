package com.mashang.starmate.domain.vo.manager;

import lombok.Data;

/**
 * 地区列表VO
 * <p>
 * 用于管理端返回地区下拉列表数据，供教练/学员等模块选择地区时使用。
 * 对应接口：管理端-地区查询-获取地区列表。
 * </p>
 *
 * @author StarMate
 */
@Data
public class AreaListVO {

    /** 地区唯一标识ID */
    private Long id;

    /** 地区名称（如：北京市、朝阳区等） */
    private String name;
}
