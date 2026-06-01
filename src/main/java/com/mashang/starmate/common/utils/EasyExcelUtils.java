package com.mashang.starmate.common.utils;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.alibaba.excel.write.metadata.fill.FillConfig;
import lombok.extern.slf4j.Slf4j;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.List;

/**
 * EasyExcel工具类——企业级Excel导出封装
 *
 * @author StarMate
 */
@Slf4j
public final class EasyExcelUtils {

    private EasyExcelUtils() {}

    /**
     * 导出单Sheet数据到HTTP响应
     *
     * @param response  HTTP响应
     * @param fileName  下载文件名（不含扩展名）
     * @param sheetName Sheet名称
     * @param headClass 表头模型Class（标注@ExcelProperty）
     * @param data      数据集合
     */
    public static <T> void export(HttpServletResponse response,
                                   String fileName,
                                   String sheetName,
                                   Class<T> headClass,
                                   Collection<T> data) {
        try {
            setExcelResponse(response, fileName);
            EasyExcel.write(response.getOutputStream(), headClass)
                    .sheet(sheetName)
                    .doWrite(data);
        } catch (IOException e) {
            log.error("Excel导出失败 fileName={}", fileName, e);
            throw new RuntimeException("Excel导出失败", e);
        }
    }

    /**
     * 导出带合并单元格的Excel（通过模板填充）
     *
     * @param response   HTTP响应
     * @param fileName   下载文件名（不含扩展名）
     * @param templatePath 模板ClassPath路径
     * @param sheetName  Sheet名称
     * @param headClass  表头模型Class
     * @param data       数据集合
     */
    public static <T> void exportWithTemplate(HttpServletResponse response,
                                               String fileName,
                                               String templatePath,
                                               String sheetName,
                                               Class<T> headClass,
                                               Collection<T> data) {
        try {
            setExcelResponse(response, fileName);
            ExcelWriter writer = EasyExcel.write(response.getOutputStream(), headClass)
                    .withTemplate(templatePath)
                    .build();
            WriteSheet sheet = EasyExcel.writerSheet(sheetName).build();
            FillConfig fillConfig = FillConfig.builder().forceNewRow(true).build();
            writer.fill(data, fillConfig, sheet);
            writer.finish();
        } catch (IOException e) {
            log.error("Excel模板导出失败 fileName={}", fileName, e);
            throw new RuntimeException("Excel模板导出失败", e);
        }
    }

    /**
     * 导出多Sheet数据到HTTP响应
     *
     * @param response HTTP响应
     * @param fileName 下载文件名（不含扩展名）
     * @param sheets   Sheet定义列表
     */
    public static void exportMultiSheet(HttpServletResponse response,
                                         String fileName,
                                         List<SheetDefinition<?>> sheets) {
        try {
            setExcelResponse(response, fileName);
            ExcelWriter writer = EasyExcel.write(response.getOutputStream()).build();
            for (int i = 0; i < sheets.size(); i++) {
                SheetDefinition<?> def = sheets.get(i);
                WriteSheet sheet = EasyExcel.writerSheet(i, def.sheetName)
                        .head(def.headClass)
                        .build();
                writer.write(def.data, sheet);
            }
            writer.finish();
        } catch (IOException e) {
            log.error("Excel多Sheet导出失败 fileName={}", fileName, e);
            throw new RuntimeException("Excel多Sheet导出失败", e);
        }
    }

    /**
     * 设置Excel下载响应头
     */
    private static void setExcelResponse(HttpServletResponse response, String fileName) {
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding(StandardCharsets.UTF_8.name());
        String encodedFileName = URLEncoder.encode(fileName, StandardCharsets.UTF_8)
                .replaceAll("\\+", "%20");
        response.setHeader("Content-Disposition",
                "attachment; filename*=UTF-8''" + encodedFileName + ".xlsx");
    }

    /**
     * Sheet定义——用于多Sheet导出
     */
    public static class SheetDefinition<T> {
        private final String sheetName;
        private final Class<T> headClass;
        private final Collection<T> data;

        public SheetDefinition(String sheetName, Class<T> headClass, Collection<T> data) {
            this.sheetName = sheetName;
            this.headClass = headClass;
            this.data = data;
        }
    }
}
