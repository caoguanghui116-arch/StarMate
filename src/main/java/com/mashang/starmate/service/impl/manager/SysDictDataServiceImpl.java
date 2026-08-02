package com.mashang.starmate.service.impl.manager;

import com.mashang.starmate.service.manager.ISysDictDataService;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * 字典数据服务实现类
 *
 * <p>实现 {@link ISysDictDataService} 接口，提供字典数据的查询功能。
 * 当前实现采用静态内存字典（HashMap），适用于字典数据量小、不经常变动的场景。
 *
 * <p>该类位于 system 服务模块的实现层，是系统中所有状态码→中文标签转换的入口。
 *
 * <h3>字典数据结构详解：</h3>
 * <p>使用两级 Map 嵌套结构存储字典数据：
 * <pre>
 * DICT_MAP (HashMap&lt;String, Map&lt;String, String&gt;&gt;) —— 外层 Map
 *   ├── Key (String): dictType —— 字典类型编码，标识一组字典数据的业务含义
 *   └── Value (Map&lt;String, String&gt;): 子 Map
 *         ├── Key (String): dictValue —— 数据库中存储的状态码（如 "0", "1"）
 *         └── Value (String): dictLabel —— 对应的中文显示标签（如 "正常", "停用"）
 * </pre>
 *
 * <h3>已内置的字典类型及含义：</h3>
 * <ul>
 *   <li><b>place_status（场地状态）</b>：
 *     <ul>
 *       <li>"0" → "正常" —— 场地正常运营中</li>
 *       <li>"1" → "停用" —— 场地已停用</li>
 *     </ul>
 *   </li>
 *   <li><b>place_type（场地类型）</b>：
 *     <ul>
 *       <li>"0" → "训练场" —— 用于驾校学员日常训练</li>
 *       <li>"1" → "考场" —— 用于正式驾驶考试</li>
 *     </ul>
 *   </li>
 *   <li><b>user_status（用户状态）</b>：
 *     <ul>
 *       <li>"0" → "正常" —— 用户账号正常可用</li>
 *       <li>"1" → "停用" —— 用户账号已被禁用</li>
 *     </ul>
 *   </li>
 * </ul>
 *
 * <h3>关于 Thread-Safety 的说明：</h3>
 * <p>DICT_MAP 在静态初始化块（static {}）中一次性完成数据的填充，之后所有操作均为只读（get/containsKey）。
 * 在类加载阶段由 JVM 保证静态初始化块的线程安全性，无需额外同步措施。
 * HashMap 在多线程只读场景下是安全的。
 *
 * @author StarMate
 */
@Service  // 标识该类为 Spring Service 层组件
public class SysDictDataServiceImpl implements ISysDictDataService {

    /**
     * 内置字典数据映射表（静态常量化，类加载时初始化）
     *
     * <p>数据结构：dictType（字典类型编码） → (dictValue（字典值） → dictLabel（字典标签）)
     *
     * <p>设计说明：
     * <ul>
     *   <li>使用 static final 修饰，确保全局唯一且不可变引用，所有线程共享同一份数据</li>
     *   <li>当前为内存静态字典，适合字典项少、不频繁变动的场景。若字典数据量增大或需要动态管理，
     *       可升级为数据库存储 + Redis 缓存的方案</li>
     *   <li>可通过 @PostConstruct 从数据库加载字典数据替换静态初始化块，实现动态字典管理</li>
     * </ul>
     */
    private static final Map<String, Map<String, String>> DICT_MAP = new HashMap<>();

    /*
     * 静态初始化块：在类加载时执行，填充所有内置字典数据
     * JVM 保证 clinit 方法的线程安全性，多线程环境下不会出现并发初始化问题
     */
    static {
        // ===== 场地状态字典 =====
        Map<String, String> placeStatus = new HashMap<>();
        placeStatus.put("0", "正常");   // 场地正常运行
        placeStatus.put("1", "停用");   // 场地已停用
        DICT_MAP.put("place_status", placeStatus);

        // ===== 场地类型字典 =====
        Map<String, String> placeType = new HashMap<>();
        placeType.put("0", "训练场");   // 学员日常练车场地
        placeType.put("1", "考场");     // 正式考试场地
        DICT_MAP.put("place_type", placeType);

        // ===== 用户状态字典 =====
        Map<String, String> userStatus = new HashMap<>();
        userStatus.put("0", "正常");   // 用户账号正常
        userStatus.put("1", "停用");   // 用户账号被禁用
        DICT_MAP.put("user_status", userStatus);
    }

    /**
     * 根据字典类型和字典值获取对应的中文标签（显示名称）
     *
     * <p>查找逻辑（三级兜底策略）：
     * <ol>
     *   <li><b>参数校验</b>：若 dictType 或 dictValue 任一为 null，直接返回空字符串 ""，
     *       避免后续 NPE，同时向调用方明确表示参数不合法</li>
     *   <li><b>字典类型查找</b>：在 DICT_MAP 中根据 dictType 查找子映射，若 dictType 未注册
     *       （如传入 "unknown_type"），返回 dictValue 原值作为兜底——保证前端至少能显示原始数据</li>
     *   <li><b>字典值查找</b>：在子映射中根据 dictValue 查找对应标签，使用 getOrDefault 方法，
     *       若值未配置则返回 dictValue 原值</li>
     * </ol>
     *
     * @param dictType  字典类型编码，如 "place_status"、"place_type"、"user_status"
     * @param dictValue 字典值（数据库中存储的状态码），如 "0"、"1"
     * @return 对应的中文标签；参数为 null 返回 ""；字典类型或值未找到时返回 dictValue 原值
     */
    @Override
    public String selectDictLabel(String dictType, String dictValue) {
        // 参数校验：任一参数为 null 则返回空字符串
        if (dictType == null || dictValue == null) {
            return "";
        }
        // 根据字典类型获取子映射（dictValue → dictLabel）
        Map<String, String> subMap = DICT_MAP.get(dictType);
        if (subMap == null) {
            // 字典类型不存在，返回原始值作为兜底
            return dictValue;
        }
        // 在子映射中查找标签，未找到则返回原始值
        return subMap.getOrDefault(dictValue, dictValue);
    }
}
