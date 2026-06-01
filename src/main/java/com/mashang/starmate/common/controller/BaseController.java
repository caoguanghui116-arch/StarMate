package com.mashang.starmate.common.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mashang.starmate.common.constant.HttpStatus;
import com.mashang.starmate.common.page.PageQuery;
import com.mashang.starmate.common.page.TableDataInfo;
import com.mashang.starmate.common.vo.R;

import java.util.List;

/**
 * 控制器基类
 * <p>
 * 所有业务Controller的父类，提供分页响应构建和操作结果转换的通用方法。
 * 子类直接继承即可使用这些便捷方法，减少重复代码。
 * </p>
 *
 * <h3>主要功能：</h3>
 * <ul>
 *   <li><b>分页响应（getDataTable）：</b>将MyBatis Plus的Page对象或List数据转换为前端需要的TableDataInfo格式</li>
 *   <li><b>操作结果转换（toR）：</b>将boolean或int类型的操作结果转换为统一的R响应对象</li>
 * </ul>
 *
 * <h3>使用示例：</h3>
 * <pre>{@code
 * @RestController
 * public class UserController extends BaseController {
 *
 *     @GetMapping("/list")
 *     public TableDataInfo list(PageQuery query) {
 *         Page<User> page = new Page<>(query.getPageNum(), query.getPageSize());
 *         Page<User> result = userService.page(page);
 *         return getDataTable(result);  // 自动构建分页响应
 *     }
 *
 *     @PostMapping("/add")
 *     public R<Void> add(@RequestBody User user) {
 *         boolean success = userService.save(user);
 *         return toR(success);  // true→R.ok(), false→R.fail()
 *     }
 * }
 * }</pre>
 *
 * @author StarMate
 */
public class BaseController {

    /**
     * 将MyBatis Plus分页结果转换为TableDataInfo
     * <p>
     * 提取Page对象中的分页信息（总记录数、当前页数据）和状态码，
     * 组装为标准的分页响应格式。
     * </p>
     *
     * @param page MyBatis Plus分页查询结果，包含records和total
     * @return 标准分页响应对象，code=200, msg="查询成功"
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
     * 根据数据列表和总数构建分页响应
     * <p>
     * 适用于非MyBatis Plus分页场景，手动传入列表和总数。
     * </p>
     *
     * @param list  当前页的数据列表，可为null
     * @param total 总记录数
     * @return 标准分页响应对象，code=200, msg="查询成功"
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
     * 根据列表构建分页响应（total取列表的size）
     * <p>
     * 适用于不分页但需要统一响应格式的场景（查询少量数据的全量返回），
     * 此时total等于list的size。
     * </p>
     *
     * @param list 数据列表，可为null（null时total=0）
     * @return 标准分页响应对象，code=200, msg="查询成功"
     */
    protected TableDataInfo getDataTable(List<?> list) {
        return getDataTable(list, list != null ? list.size() : 0);
    }

    /**
     * 将boolean类型的操作结果转换为R响应
     * <p>
     * true → R.ok()（操作成功），false → R.fail()（操作失败）。
     * 适用于service层返回boolean的增删改操作。
     * </p>
     *
     * @param result 操作是否成功，true表示成功
     * @return 成功时返回code=200, msg="操作成功"；失败时返回code=500, msg="操作失败"
     */
    protected R toR(boolean result) {
        return result ? R.ok() : R.fail();
    }

    /**
     * 将int类型的操作结果（影响行数）转换为R响应
     * <p>
     * 影响行数 > 0 → R.ok()（操作成功），否则 → R.fail()（操作失败）。
     * 适用于MyBatis Plus的增删改操作（返回值为影响行数）。
     * </p>
     *
     * @param result 数据库操作影响的行数，>0表示至少有一条记录被修改
     * @return 成功时返回code=200, msg="操作成功"；失败时返回code=500, msg="操作失败"
     */
    protected R toR(int result) {
        return result > 0 ? R.ok() : R.fail();
    }
}
