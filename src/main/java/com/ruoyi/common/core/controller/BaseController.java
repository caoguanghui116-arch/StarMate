package com.ruoyi.common.core.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.common.core.domain.R;
import com.ruoyi.common.core.page.PageQuery;
import com.ruoyi.common.core.page.TableDataInfo;
import com.mashang.starmate.common.constant.HttpStatus;

import java.util.List;

/**
 * 控制器基类（RuoYi兼容层）
 * 提供分页响应构建和操作结果转换的通用方法
 *
 * @author StarMate
 */
public class BaseController {

    /**
     * 将MyBatis Plus分页结果转换为TableDataInfo
     *
     * @param page MyBatis Plus分页对象
     * @return 分页响应对象
     */
    protected TableDataInfo getDataTable(Page<?> page) {
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(HttpStatus.SUCCESS);
        rspData.setMsg("查询成功");
        rspData.setRows(page.getRecords());
        rspData.setTotal(page.getTotal());
        return rspData;
    }

    /**
     * 根据列表和总数构建分页响应
     *
     * @param list  数据列表
     * @param total 总记录数
     * @return 分页响应对象
     */
    protected TableDataInfo getDataTable(List<?> list, long total) {
        TableDataInfo rspData = new TableDataInfo();
        rspData.setCode(HttpStatus.SUCCESS);
        rspData.setMsg("查询成功");
        rspData.setRows(list);
        rspData.setTotal(total);
        return rspData;
    }

    /**
     * 根据列表构建分页响应（total取列表size）
     *
     * @param list 数据列表
     * @return 分页响应对象
     */
    protected TableDataInfo getDataTable(List<?> list) {
        return getDataTable(list, list != null ? list.size() : 0);
    }

    /**
     * 将boolean操作结果转换为R响应
     *
     * @param result 操作是否成功
     * @return R响应对象
     */
    protected R toR(boolean result) {
        return result ? R.ok() : R.fail();
    }

    /**
     * 将int操作结果（影响行数）转换为R响应
     *
     * @param result 影响行数，大于0表示成功
     * @return R响应对象
     */
    protected R toR(int result) {
        return result > 0 ? R.ok() : R.fail();
    }
}
