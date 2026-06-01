package com.mashang.starmate.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

/**
 * 地区信息实体类
 * 映射数据库表：area（地区/行政区划表）
 * 用于管理中国行政区划信息，支持省、市、县三级地区数据
 * 可用于场地选址、学员地区统计等功能
 *
 * @author StarMate
 */
@Data
public class Area {

    /**
     * 地区ID（主键）
     * MyBatis Plus注解：@TableId(type = IdType.AUTO) — 主键自增策略
     * 对应行政区划代码
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 上级地区ID
     * 关联自身表的parent_id，标识上级行政区划
     * 如：北京市的parentId为国家ID，朝阳区的parentId为北京市ID
     */
    private Long parentId;

    /**
     * 地区名称
     * 行政区划的标准名称，如"北京市"、"朝阳区"
     */
    private String name;

    /**
     * 行政区划级别
     * 取值范围：省份、城市、区县
     */
    private String administrativeRegion;

    /**
     * 省份
     * 所属省份名称
     */
    private String province;

    /**
     * 城市
     * 所属城市名称
     */
    private String city;

    /**
     * 区县
     * 所属区县名称
     */
    private String county;

    /**
     * 行政区划代码
     * 国家标准的行政区划编码，如"110105"（北京市朝阳区）
     */
    private String zoneCode;

    /**
     * 邮政编码
     * 地区的邮政编码
     */
    private String postcode;

    /**
     * 简称
     * 地区的简称，如"京"、"沪"
     */
    private String forShort;

    /**
     * 拼音
     * 地区名称的全拼，如"Beijing"
     */
    private String spell;

    /**
     * 简拼
     * 地区名称的拼音缩写，如"BJ"
     */
    private String logogram;

    /**
     * 首字母
     * 地区名称的首字母，如"B"
     */
    private String initial;

    /**
     * 英文名称
     * 地区的英文名称
     */
    private String englishName;

    /**
     * 经度
     * 地区的中心经度坐标
     */
    private String longitude;

    /**
     * 纬度
     * 地区的中心纬度坐标
     */
    private String latitude;

    /**
     * 上级路径
     * 上级地区的层级路径，用"/"分隔，如"1/110000/"
     */
    private String parentPath;

    /**
     * 层级
     * 地区的层级深度
     * 取值范围：1=国家, 2=省份, 3=城市, 4=区县
     */
    private Long level;

    /**
     * 完整路径
     * 地区的完整名称路径，如"中国/北京市/朝阳区"
     */
    private String fullPath;
}
