package com.mashang.starmate.service.manager;

/**
 * 字典数据服务接口
 *
 * <p>字典数据是系统中用于管理键值对映射关系的功能模块，将业务状态码（如 "0"、"1"）转换为可读的中文标签
 * （如 "正常"、"停用"），广泛应用于前端展示、数据导出、报表生成等场景。
 *
 * <h3>字典数据结构说明：</h3>
 * <pre>
 * DICT_MAP (顶层Map)
 *   ├── dictType = "place_status"  (字典类型，表示"场地状态")
 *   │     ├── dictValue = "0" → dictLabel = "正常"
 *   │     └── dictValue = "1" → dictLabel = "停用"
 *   ├── dictType = "place_type"   (字典类型，表示"场地类型")
 *   │     ├── dictValue = "0" → dictLabel = "训练场"
 *   │     └── dictValue = "1" → dictLabel = "考场"
 *   └── dictType = "user_status"  (字典类型，表示"用户状态")
 *         ├── dictValue = "0" → dictLabel = "正常"
 *         └── dictValue = "1" → dictLabel = "停用"
 * </pre>
 *
 * <h3>字典数据的用途：</h3>
 * <ul>
 *   <li><b>前后端解耦</b>：数据库中存储简洁的状态码（如 "0"、"1"），前端展示时通过字典服务转换为中文标签。当需要修改显示文字时，
 *       只需修改字典配置，无需改动数据库中的存储值</li>
 *   <li><b>数据展示标准化</b>：统一管理所有业务字段的值-标签映射，避免硬编码 if/else 或 switch 进行翻译，减少代码冗余</li>
 *   <li><b>国际化基础</b>：当前字典仅支持中文标签，未来可扩展为多语言字典，根据用户语言环境返回对应语言的标签</li>
 *   <li><b>下拉选项数据源</b>：前端下拉框（如状态筛选、类型选择）的数据源可直接从字典服务获取，保证前后端数据一致性</li>
 * </ul>
 *
 * @author StarMate
 */
public interface ISysDictDataService {

    /**
     * 根据字典类型和字典值获取对应的中文标签（显示名称）
     *
     * <p>查找逻辑：先根据 dictType 定位到该类型的子映射 Map，再根据 dictValue 查找对应的 dictLabel。
     * 若字典类型不存在或字典值未配置，则返回原值 dictValue 本身作为兜底（不会返回 null 或空字符串）。
     *
     * @param dictType  字典类型编码，如 "place_status"（场地状态）、"place_type"（场地类型）、"user_status"（用户状态）
     * @param dictValue 字典值（通常是存储到数据库的状态码），如 "0"、"1"
     * @return 对应的中文标签（如 "正常"、"停用"、"训练场"等）；
     *         若 dictType 或 dictValue 为 null，返回空字符串 ""；
     *         若字典类型存在但值未配置，返回 dictValue 原值
     */
    String selectDictLabel(String dictType, String dictValue);
}
