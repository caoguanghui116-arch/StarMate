package com.mashang.starmate.common.utils.poi;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.annotation.ExcelProperty;
import com.mashang.starmate.common.annotation.Excel;
import lombok.extern.slf4j.Slf4j;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.lang.reflect.Field;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 * Excel导出工具（基于EasyExcel实现）
 * <p>
 * 与 {@link com.mashang.starmate.common.utils.EasyExcelUtils} 不同，
 * 本工具类通过反射解析实体类的注解来动态构建表头和填充数据，
 * 适用于需要灵活导出不同实体类的场景。
 * </p>
 *
 * <h3>核心功能：</h3>
 * <ol>
 *   <li><b>表头解析：</b>优先读取 @ExcelProperty 注解，其次读取 @Excel 注解，都不存在则忽略该字段</li>
 *   <li><b>数据填充：</b>通过反射读取字段值，按表头声明顺序排列到Excel行中</li>
 *   <li><b>缓存优化：</b>使用volatile字段缓存表头映射，避免重复反射解析</li>
 * </ol>
 *
 * <h3>使用示例：</h3>
 * <pre>{@code
 * ExcelUtil<UserExportVO> util = new ExcelUtil<>(UserExportVO.class);
 * util.exportExcel(response, userList, "用户数据");
 * }</pre>
 *
 * <h3>与EasyExcelUtils的区别：</h3>
 * <p>
 * - EasyExcelUtils：需要数据类已标注@ExcelProperty，适合固定格式导出<br>
 * - ExcelUtil：同时兼容@Excel和@ExcelProperty注解，更灵活，适合自定义注解场景
 * </p>
 *
 * @param <T> 导出数据的实体类型，字段上需标注@Excel或@ExcelProperty注解
 * @author StarMate
 */
@Slf4j
public class ExcelUtil<T> {

    /** 导出数据对应的实体类 */
    private final Class<T> clazz;

    /**
     * 缓存的表头列表（字段名→表头名的映射）
     * <p>使用volatile保证多线程可见性，首次构建后缓存复用。</p>
     */
    private volatile List<List<String>> cachedHead;

    /**
     * 构造Excel导出工具
     *
     * @param clazz 导出实体类的Class对象，字段上需标注@Excel或@ExcelProperty注解
     */
    public ExcelUtil(Class<T> clazz) {
        this.clazz = clazz;
    }

    /**
     * 导出Excel到HTTP响应
     * <p>
     * 自动解析实体类注解构建表头，通过反射读取数据填充，通过HTTP响应下载。
     * 如果集合为空，导出仅含表头的空Excel文件。
     * </p>
     *
     * @param response  HTTP响应对象
     * @param list      待导出的数据集合，可为null或空集合
     * @param sheetName Excel工作表名称，同时也是下载文件名
     */
    public void exportExcel(HttpServletResponse response, Collection<T> list, String sheetName) {
        try {
            // 设置HTTP响应头（Content-Type、文件名编码）
            setExcelResponse(response, sheetName);
            // 通过反射构建表头
            List<List<String>> head = buildHead();
            // 流式写入Excel
            EasyExcel.write(response.getOutputStream())
                    .head(head)
                    .sheet(sheetName)
                    .doWrite(buildDataList(list));
        } catch (IOException e) {
            log.error("Excel导出失败", e);
            throw new RuntimeException("Excel导出失败", e);
        }
    }

    /**
     * 构建表头（优先@ExcelProperty，回退@Excel，最后忽略）
     * <p>
     * 解析策略：
     * <ol>
     *   <li>如果字段标注了{@code @ExcelProperty}且设置了value，使用其第一个值作为表头</li>
     *   <li>如果字段标注了{@code @Excel}且name不为空，使用name作为表头</li>
     *   <li>两者都不满足，该字段不导出</li>
     * </ol>
     * 表头结果会缓存到cachedHead，后续调用直接返回缓存值。
     * </p>
     *
     * @return 表头列表，每个元素是一个单列名列表（此处每列只有一个名称，不含多级表头）
     */
    private List<List<String>> buildHead() {
        // 如果已有缓存，直接返回，避免重复反射
        if (cachedHead != null) return cachedHead;

        List<List<String>> head = new ArrayList<>();
        // 遍历实体类的所有字段
        for (Field field : clazz.getDeclaredFields()) {
            // 解析字段对应的表头名称
            String headerName = resolveHeaderName(field);
            // 如果无法解析到表头名（字段未标注导出注解），跳过该字段
            if (headerName == null) continue;
            // 每个表头包装为单元素List（EasyExcel支持多级表头，此处仅用单级）
            head.add(Collections.singletonList(headerName));
        }
        // 缓存结果，后续复用
        cachedHead = head;
        return head;
    }

    /**
     * 解析单个字段的表头名称
     * <p>
     * 优先级：@ExcelProperty > @Excel > null（null表示不导出该字段）
     * </p>
     *
     * @param field 实体类的字段
     * @return 表头名称，如果字段不应导出则返回null
     */
    private String resolveHeaderName(Field field) {
        // 优先检查 @ExcelProperty 注解（EasyExcel原生注解）
        ExcelProperty ep = field.getAnnotation(ExcelProperty.class);
        if (ep != null && ep.value().length > 0) {
            return ep.value()[0];
        }
        // 回退检查 @Excel 注解（系统自定义注解）
        Excel excel = field.getAnnotation(Excel.class);
        if (excel != null && !excel.name().isEmpty()) {
            return excel.name();
        }
        // 两者都不存在或未设置name，该字段不导出
        return null;
    }

    /**
     * 将实体列表转为 {@code List<Map<Integer, Object>>}，按表头顺序填充
     * <p>
     * 每行数据为一个Map，Key是列索引（从0开始），Value是单元格值。
     * 通过反射获取每个字段的值，如果反射访问失败则该单元格置为null。
     * </p>
     *
     * @param list 实体数据集合
     * @return 转换后的行列数据，可直接写入EasyExcel
     */
    private List<Map<Integer, Object>> buildDataList(Collection<T> list) {
        // 获取按声明顺序排列的导出字段列表
        List<Field> sortedFields = getSortedExcelFields();
        List<Map<Integer, Object>> rows = new ArrayList<>();
        for (T item : list) {
            Map<Integer, Object> row = new LinkedHashMap<>(); // 保持列顺序
            for (int i = 0; i < sortedFields.size(); i++) {
                try {
                    // 设置可访问（包括private字段），然后通过反射获取字段值
                    sortedFields.get(i).setAccessible(true);
                    row.put(i, sortedFields.get(i).get(item));
                } catch (IllegalAccessException e) {
                    // 反射访问失败时，该单元格置为null
                    row.put(i, null);
                }
            }
            rows.add(row);
        }
        return rows;
    }

    /**
     * 获取按声明顺序排列的导出字段列表
     * <p>
     * 遍历实体类所有字段，筛选出标注了@Excel或@ExcelProperty的字段，
     * 保持字段在类中的声明顺序。
     * </p>
     *
     * @return 导出字段列表，按声明顺序排列
     */
    private List<Field> getSortedExcelFields() {
        List<Field> fields = new ArrayList<>();
        for (Field field : clazz.getDeclaredFields()) {
            // 只保留可解析到表头名的字段
            if (resolveHeaderName(field) != null) {
                fields.add(field);
            }
        }
        return fields;
    }

    /**
     * 设置Excel下载的HTTP响应头
     * <p>
     * 配置Content-Type为Excel MIME类型，使用UTF-8编码并编码中文文件名。
     * 文件名会在HTTP响应头的Content-Disposition中使用RFC 5987格式传递。
     * </p>
     *
     * @param response HTTP响应对象
     * @param fileName 文件名（不含扩展名），会自动追加.xlsx后缀
     */
    private void setExcelResponse(HttpServletResponse response, String fileName) {
        // Excel 2007+ 对应的MIME类型
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding(StandardCharsets.UTF_8.name());
        // URL编码文件名，确保中文文件名在各浏览器中正常显示
        String encoded = URLEncoder.encode(fileName, StandardCharsets.UTF_8).replaceAll("\\+", "%20");
        response.setHeader("Content-Disposition",
                "attachment; filename*=UTF-8''" + encoded + ".xlsx");
    }
}
