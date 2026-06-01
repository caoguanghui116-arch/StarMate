package com.mashang.starmate.common.page;

import lombok.Data;

/**
 * 分页查询参数对象
 * <p>
 * 封装前端传入的分页查询请求参数，包括页码、每页条数、排序列和排序方向。
 * Controller接收此对象后，构建MyBatis Plus的Page对象进行分页查询。
 * </p>
 *
 * <h3>使用示例：</h3>
 * <pre>{@code
 * @GetMapping("/list")
 * public TableDataInfo list(PageQuery query) {
 *     // 使用PageQuery中的参数构建分页对象
 *     Page<User> page = new Page<>(query.getPageNum(), query.getPageSize());
 *     // 执行业务查询...
 * }
 * }</pre>
 *
 * <h3>前端传参格式：</h3>
 * <pre>
 * GET /api/users/list?pageNum=1&pageSize=20&orderByColumn=createTime&isAsc=asc
 * </pre>
 *
 * @author StarMate
 */
@Data
public class PageQuery {

    /**
     * 当前页码，从1开始计数
     * <p>默认值为1（第1页）。前端未传入时使用此默认值。</p>
     */
    private Integer pageNum = 1;

    /**
     * 每页显示的记录数
     * <p>默认值为10条。可根据业务需求调整，建议设置上限防止一次查询数据量过大。</p>
     */
    private Integer pageSize = 10;

    /**
     * 排序字段名（数据库列名，非Java属性名）
     * <p>例如："create_time"、"update_time"。为空时不排序。</p>
     */
    private String orderByColumn;

    /**
     * 排序方向
     * <p>可选值："asc"（升序）或 "desc"（降序），默认为"desc"（降序）。</p>
     */
    private String isAsc = "desc";
}
