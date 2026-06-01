package com.ruoyi.common.core.page;

import lombok.Data;

/**
 * 分页查询参数（RuoYi兼容层）
 * 封装前端传入的分页参数
 *
 * @author StarMate
 */
@Data
public class PageQuery {

    /** 当前页码，默认第1页 */
    private Integer pageNum = 1;

    /** 每页记录数，默认10条 */
    private Integer pageSize = 10;

    /** 排序列 */
    private String orderByColumn;

    /** 排序方向（asc/desc） */
    private String isAsc = "desc";
}
