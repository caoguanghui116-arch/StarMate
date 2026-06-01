package com.ruoyi.system.service.impl;

import com.ruoyi.system.service.ISysDictDataService;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * 字典数据服务实现
 * 提供基本的字典类型->字典值->标签映射
 *
 * @author StarMate
 */
@Service
public class SysDictDataServiceImpl implements ISysDictDataService {

    /** 内置字典数据映射：dictType -> (dictValue -> dictLabel) */
    private static final Map<String, Map<String, String>> DICT_MAP = new HashMap<>();

    static {
        // 地点状态
        Map<String, String> placeStatus = new HashMap<>();
        placeStatus.put("0", "正常");
        placeStatus.put("1", "停用");
        DICT_MAP.put("place_status", placeStatus);

        // 地点类型
        Map<String, String> placeType = new HashMap<>();
        placeType.put("0", "训练场");
        placeType.put("1", "考场");
        DICT_MAP.put("place_type", placeType);

        // 用户状态
        Map<String, String> userStatus = new HashMap<>();
        userStatus.put("0", "正常");
        userStatus.put("1", "停用");
        DICT_MAP.put("user_status", userStatus);
    }

    @Override
    public String selectDictLabel(String dictType, String dictValue) {
        if (dictType == null || dictValue == null) {
            return "";
        }
        Map<String, String> subMap = DICT_MAP.get(dictType);
        if (subMap == null) {
            return dictValue;
        }
        return subMap.getOrDefault(dictValue, dictValue);
    }
}
