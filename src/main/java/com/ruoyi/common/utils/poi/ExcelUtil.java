package com.ruoyi.common.utils.poi;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.ruoyi.common.annotation.Excel;
import lombok.extern.slf4j.Slf4j;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.lang.reflect.Field;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 * Excel导出工具（RuoYi兼容层——基于EasyExcel实现）
 * <p>
 * 自动识别@Excel(RuoYi)和@ExcelProperty(EasyExcel)两种注解，
 * 优先使用@ExcelProperty，回退到@Excel。
 *
 * @author StarMate
 */
@Slf4j
public class ExcelUtil<T> {

    private final Class<T> clazz;

    /** 缓存字段名→表头名的映射，避免重复反射 */
    private volatile List<List<String>> cachedHead;

    public ExcelUtil(Class<T> clazz) {
        this.clazz = clazz;
    }

    /**
     * 导出Excel到HTTP响应
     */
    public void exportExcel(HttpServletResponse response, Collection<T> list, String sheetName) {
        try {
            setExcelResponse(response, sheetName);
            List<List<String>> head = buildHead();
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
     * 构建表头（优先@ExcelProperty，回退@Excel，最后用字段名）
     */
    private List<List<String>> buildHead() {
        if (cachedHead != null) return cachedHead;

        List<List<String>> head = new ArrayList<>();
        for (Field field : clazz.getDeclaredFields()) {
            String headerName = resolveHeaderName(field);
            if (headerName == null) continue; // 跳过无注解且非导出的字段
            head.add(Collections.singletonList(headerName));
        }
        cachedHead = head;
        return head;
    }

    /**
     * 解析字段的表头名称
     */
    private String resolveHeaderName(Field field) {
        ExcelProperty ep = field.getAnnotation(ExcelProperty.class);
        if (ep != null && ep.value().length > 0) {
            return ep.value()[0];
        }
        Excel excel = field.getAnnotation(Excel.class);
        if (excel != null && !excel.name().isEmpty()) {
            return excel.name();
        }
        return null;
    }

    /**
     * 将实体列表转为List<Map>，按表头顺序填充
     */
    private List<Map<Integer, Object>> buildDataList(Collection<T> list) {
        List<Field> sortedFields = getSortedExcelFields();
        List<Map<Integer, Object>> rows = new ArrayList<>();
        for (T item : list) {
            Map<Integer, Object> row = new LinkedHashMap<>();
            for (int i = 0; i < sortedFields.size(); i++) {
                try {
                    sortedFields.get(i).setAccessible(true);
                    row.put(i, sortedFields.get(i).get(item));
                } catch (IllegalAccessException e) {
                    row.put(i, null);
                }
            }
            rows.add(row);
        }
        return rows;
    }

    /**
     * 获取按声明顺序排列的导出字段
     */
    private List<Field> getSortedExcelFields() {
        List<Field> fields = new ArrayList<>();
        for (Field field : clazz.getDeclaredFields()) {
            if (resolveHeaderName(field) != null) {
                fields.add(field);
            }
        }
        return fields;
    }

    /**
     * 设置Excel下载响应头
     */
    private void setExcelResponse(HttpServletResponse response, String fileName) {
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding(StandardCharsets.UTF_8.name());
        String encoded = URLEncoder.encode(fileName, StandardCharsets.UTF_8).replaceAll("\\+", "%20");
        response.setHeader("Content-Disposition",
                "attachment; filename*=UTF-8''" + encoded + ".xlsx");
    }
}
