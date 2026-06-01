package com.ruoyi.system.service;

/**
 * 字典数据服务接口（RuoYi兼容层）
 *
 * @author StarMate
 */
public interface ISysDictDataService {

    /**
     * 根据字典类型和字典值获取字典标签
     *
     * @param dictType  字典类型
     * @param dictValue 字典值
     * @return 字典标签，未找到返回空字符串
     */
    String selectDictLabel(String dictType, String dictValue);
}
