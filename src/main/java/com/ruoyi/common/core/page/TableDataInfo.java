package com.ruoyi.common.core.page;

import java.util.List;

/**
 * 表格分页数据对象（RuoYi兼容层，委托给com.mashang.starmate.common.page.TableDataInfo）
 *
 * @author StarMate
 */
public class TableDataInfo<T> {

    /** 总记录数 */
    private long total;

    /** 列表数据 */
    private List<T> rows;

    /** 消息状态码 */
    private int code;

    /** 消息内容 */
    private String msg;

    public TableDataInfo() {}

    public TableDataInfo(List<T> list, long total) {
        this.rows = list;
        this.total = total;
    }

    public long getTotal() { return total; }
    public void setTotal(long total) { this.total = total; }

    public List<?> getRows() { return rows; }
    public void setRows(List<T> rows) { this.rows = rows; }

    public int getCode() { return code; }
    public void setCode(int code) { this.code = code; }

    public String getMsg() { return msg; }
    public void setMsg(String msg) { this.msg = msg; }
}
