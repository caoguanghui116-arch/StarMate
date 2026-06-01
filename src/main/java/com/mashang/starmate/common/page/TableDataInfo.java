package com.mashang.starmate.common.page;

import java.io.Serializable;
import java.util.List;

/**
 * 表格分页数据响应对象
 * <p>
 * 封装分页查询的响应数据，用于前端表格组件（如Element UI的el-table）的数据绑定。
 * 包含四个核心字段：总记录数(total)、当前页数据列表(rows)、状态码(code)、消息(msg)。
 * </p>
 *
 * <h3>JSON响应示例：</h3>
 * <pre>{@code
 * {
 *   "code": 200,
 *   "msg": "查询成功",
 *   "total": 100,
 *   "rows": [
 *     { "id": 1, "name": "张三" },
 *     { "id": 2, "name": "李四" }
 *   ]
 * }
 * }</pre>
 *
 * <h3>泛型说明：</h3>
 * <p>
 * {@code <T>} 表示每行数据的类型，如 {@code TableDataInfo<User>}。
 * rows字段返回 {@code List<T>} 类型的数据列表。
 * </p>
 *
 * @param <T> 表格行数据的类型
 * @author ruoyi
 */
public class TableDataInfo<T> implements Serializable
{
    private static final long serialVersionUID = 1L;

    /**
     * 总记录数
     * <p>数据库中满足查询条件的总记录数（非当前页记录数）。
     * 前端分页组件根据此值计算总页数和显示分页控件。</p>
     */
    private long total;

    /**
     * 当前页的数据列表
     * <p>存放当前页码对应的记录集合。</p>
     */
    private List<T> rows;

    /**
     * 消息状态码
     * <p>与HTTP状态码对应，如200表示成功，500表示错误。
     * 参见 {@link com.mashang.starmate.common.constant.HttpStatus}。</p>
     */
    private int code;

    /**
     * 消息内容
     * <p>响应提示信息，如"查询成功"、"操作成功"或错误详情。</p>
     */
    private String msg;

    /**
     * 无参构造函数
     * <p>创建一个空的表格数据对象，之后通过setter设置各字段值。</p>
     */
    public TableDataInfo()
    {
    }

    /**
     * 带数据的构造函数
     * <p>直接传入数据列表和总记录数，创建时可快速初始化。</p>
     *
     * @param list  当前页的数据列表
     * @param total 总记录数
     */
    public TableDataInfo(List<T> list, long total)
    {
        this.rows = list;
        this.total = total;
    }

    /**
     * 获取总记录数
     *
     * @return 数据库中满足条件的总记录数
     */
    public long getTotal()
    {
        return total;
    }

    /**
     * 设置总记录数
     *
     * @param total 总记录数
     */
    public void setTotal(long total)
    {
        this.total = total;
    }

    /**
     * 获取当前页数据列表
     *
     * @return 当前页的数据列表，可能为null
     */
    public List<?> getRows()
    {
        return rows;
    }

    /**
     * 设置当前页数据列表
     *
     * @param rows 数据列表
     */
    public void setRows(List<T> rows)
    {
        this.rows = rows;
    }

    /**
     * 获取消息状态码
     *
     * @return 状态码，如200、500等
     */
    public int getCode()
    {
        return code;
    }

    /**
     * 设置消息状态码
     *
     * @param code 状态码
     */
    public void setCode(int code)
    {
        this.code = code;
    }

    /**
     * 获取消息内容
     *
     * @return 提示消息
     */
    public String getMsg()
    {
        return msg;
    }

    /**
     * 设置消息内容
     *
     * @param msg 提示消息
     */
    public void setMsg(String msg)
    {
        this.msg = msg;
    }
}
