package com.mashang.starmate.common.utils;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.alibaba.excel.write.metadata.fill.FillConfig;
import lombok.extern.slf4j.Slf4j;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.List;

/**
 * EasyExcel工具类——企业级Excel导出封装
 * <p>
 * 基于阿里巴巴EasyExcel库封装的工具类，提供多种Excel导出场景的便捷方法：
 * <ul>
 *   <li>单Sheet数据导出</li>
 *   <li>基于模板的导出（支持合并单元格等复杂格式）</li>
 *   <li>多Sheet数据导出（一个Excel文件包含多个Sheet）</li>
 * </ul>
 * </p>
 *
 * <h3>依赖说明：</h3>
 * <p>
 * 数据实体类需使用 {@code @ExcelProperty} 注解标注表头列名，
 * 才能在导出时自动生成表头。
 * </p>
 *
 * <h3>文件名处理：</h3>
 * <p>
 * 文件名会进行URL编码，支持中文文件名下载。Content-Disposition使用RFC 5987格式
 * （filename*=UTF-8''...），确保各浏览器正确识别中文文件名。
 * </p>
 *
 * <h3>使用示例：</h3>
 * <pre>{@code
 * // 1. 单Sheet导出
 * EasyExcelUtils.export(response, "用户列表", "用户数据", UserExportVO.class, userList);
 *
 * // 2. 模板导出
 * EasyExcelUtils.exportWithTemplate(response, "报表", "templates/report.xlsx",
 *         "报表数据", UserExportVO.class, userList);
 *
 * // 3. 多Sheet导出
 * List<SheetDefinition<?>> sheets = Arrays.asList(
 *     new SheetDefinition<>("科目二", Subject2ExportVO.class, subject2List),
 *     new SheetDefinition<>("科目三", Subject3ExportVO.class, subject3List)
 * );
 * EasyExcelUtils.exportMultiSheet(response, "综合报表", sheets);
 * }</pre>
 *
 * @author StarMate
 */
@Slf4j
public final class EasyExcelUtils {

    /** 私有构造方法，防止实例化工具类 */
    private EasyExcelUtils() {}

    /**
     * 导出单Sheet数据到HTTP响应
     * <p>
     * 最常用的导出方法，将数据集合写入一个Sheet并通过HTTP响应下载。
     * </p>
     *
     * @param <T>       数据实体类型（需标注@ExcelProperty注解）
     * @param response  HTTP响应对象，由Spring MVC注入
     * @param fileName  下载文件名（不含扩展名），支持中文，如"用户列表"
     * @param sheetName Excel工作表名称，如"用户数据"
     * @param headClass 表头实体类Class，通过@ExcelProperty定义列名和顺序
     * @param data      要导出的数据集合，可为null（导出空表格）
     */
    public static <T> void export(HttpServletResponse response,
                                   String fileName,
                                   String sheetName,
                                   Class<T> headClass,
                                   Collection<T> data) {
        try {
            // 设置HTTP响应头（Content-Type、文件名编码等）
            setExcelResponse(response, fileName);
            // 流式写入Excel，数据量大时也不会占用过多内存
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
     * <p>
     * 使用预定义的Excel模板文件，在模板中填充数据。
     * 模板可以预定义合并单元格、样式、公式等复杂格式，
     * 数据填充后保持模板的格式不变。
//     * 使用 {@link FillConfig#forceNewRow(true)} 确保填充时数据行会向下推移。
     * </p>
     *
     * @param <T>          数据实体类型
     * @param response     HTTP响应对象
     * @param fileName     下载文件名（不含扩展名）
     * @param templatePath Excel模板文件的ClassPath路径，如 "templates/report.xlsx"
     * @param sheetName    工作表名称
     * @param headClass    表头实体类Class
     * @param data         要填充的数据集合
     */
    public static <T> void exportWithTemplate(HttpServletResponse response,
                                               String fileName,
                                               String templatePath,
                                               String sheetName,
                                               Class<T> headClass,
                                               Collection<T> data) {
        try {
            setExcelResponse(response, fileName);
            // 创建ExcelWriter，绑定模板文件
            ExcelWriter writer = EasyExcel.write(response.getOutputStream(), headClass)
                    .withTemplate(templatePath)
                    .build();
            // 创建Sheet并配置填充规则：forceNewRow=true确保数据行向下推移而不覆盖模板行
            WriteSheet sheet = EasyExcel.writerSheet(sheetName).build();
            FillConfig fillConfig = FillConfig.builder().forceNewRow(true).build();
            writer.fill(data, fillConfig, sheet);
            // 必须调用finish()关闭writer，否则文件可能不完整
            writer.finish();
        } catch (IOException e) {
            log.error("Excel模板导出失败 fileName={}", fileName, e);
            throw new RuntimeException("Excel模板导出失败", e);
        }
    }

    /**
     * 导出多Sheet数据到HTTP响应
     * <p>
     * 将多组不同类型的数据写入同一个Excel文件的不同Sheet中。
     * 每个Sheet可以有不同的表头结构和数据集合。
     * </p>
     *
     * @param response HTTP响应对象
     * @param fileName 下载文件名（不含扩展名）
     * @param sheets   Sheet定义列表，每个元素包含Sheet名称、表头Class和数据集合
     */
    public static void exportMultiSheet(HttpServletResponse response,
                                         String fileName,
                                         List<SheetDefinition<?>> sheets) {
        try {
            setExcelResponse(response, fileName);
            // 创建不带表头Class的ExcelWriter，因为表头由每个Sheet单独指定
            ExcelWriter writer = EasyExcel.write(response.getOutputStream()).build();
            for (int i = 0; i < sheets.size(); i++) {
                SheetDefinition<?> def = sheets.get(i);
                // 每个Sheet使用独立的索引号(i)、名称和表头定义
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
     * 设置Excel下载的HTTP响应头
     * <p>
     * 配置Content-Type为Excel MIME类型，使用UTF-8编码并正确编码中文文件名。
     * Content-Disposition使用RFC 5987格式确保各浏览器正确解析中文文件名。
     * </p>
     *
     * @param response HTTP响应对象
     * @param fileName 文件名（不含扩展名），会被拼接.xlsx扩展名
     */
    private static void setExcelResponse(HttpServletResponse response, String fileName) {
        // 设置Excel的MIME类型
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding(StandardCharsets.UTF_8.name());
        // URL编码中文文件名，+号替换为%20（空格的标准编码）
        String encodedFileName = URLEncoder.encode(fileName, StandardCharsets.UTF_8)
                .replaceAll("\\+", "%20");
        // RFC 5987格式：attachment; filename*=UTF-8''<编码后的文件名>
        response.setHeader("Content-Disposition",
                "attachment; filename*=UTF-8''" + encodedFileName + ".xlsx");
    }

    /**
     * Sheet定义——用于多Sheet导出场景
     * <p>
     * 封装单个Sheet的元数据（Sheet名称、表头类型、数据集合）。
     * 用于 {@link #exportMultiSheet} 方法的多Sheet批量导出。
     * </p>
     *
     * @param <T> 该Sheet的数据实体类型
     */
    public static class SheetDefinition<T> {
        /** Sheet（工作表）名称 */
        private final String sheetName;
        /** 表头实体类Class，通过@ExcelProperty定义列 */
        private final Class<T> headClass;
        /** 数据集合 */
        private final Collection<T> data;

        /**
         * 构造Sheet定义
         *
         * @param sheetName Sheet名称，显示在Excel底部标签栏
         * @param headClass 表头实体类Class
         * @param data      数据集合
         */
        public SheetDefinition(String sheetName, Class<T> headClass, Collection<T> data) {
            this.sheetName = sheetName;
            this.headClass = headClass;
            this.data = data;
        }
    }
}
