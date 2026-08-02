
package com.mashang.starmate.controller.manager;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mashang.starmate.domain.entity.DrivingCar;
import com.mashang.starmate.domain.param.manager.create.DrivingCarCreate;
import com.mashang.starmate.domain.param.manager.query.DrivingCarQuery;
import com.mashang.starmate.domain.param.manager.update.DrivingCarUpdate;
import com.mashang.starmate.domain.vo.manager.DrivingCarListVo;
import com.mashang.starmate.domain.vo.manager.DrivingPayRecordVo;
import com.mashang.starmate.service.manager.IDrivingCarService;
import com.mashang.starmate.controller.base.BaseController;
import com.mashang.starmate.common.vo.R;
import com.mashang.starmate.common.page.PageQuery;
import com.mashang.starmate.common.page.TableDataInfo;

import lombok.extern.slf4j.Slf4j;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Objects;

/**
 * 管理端--车辆管理控制器
 * <p>
 * 负责驾校管理后台的车辆相关业务，包括：
 * 1. 车辆列表分页查询
 * 2. 车辆状态统计（正常/维修中/报废等）
 * 3. 车辆按条件搜索查询
 * 4. 车辆详情查看
 * 5. 新增/修改车辆信息
 * 6. 车辆维修/保养记录查询
 * </p>
 *
 * @author StarMate
 */
@Slf4j
@RestController
@Tag(name = "管理端--车辆管理")
@RequestMapping("/drivingCarManager")
public class DrivingCarController extends BaseController {

    /**
     * 车辆服务（核心业务逻辑：车辆CRUD、维修保养记录查询、状态统计）
     */
    @Autowired
    private IDrivingCarService drivingCarService;

    /**
     * 分页查询车辆列表
     * <p>
     * 接口路径: GET /drivingCarManager/drivingCarList
     * 请求参数: pageQuery - 分页参数（pageNum, pageSize）
     * 返回值: TableDataInfo 分页车辆列表数据
     * </p>
     */
    @GetMapping("/drivingCarList")
    @Operation(summary = "查询车辆列表")
    @PreAuthorize("@myExpressionUtil.myAuthority('car:manager')")
    public TableDataInfo<DrivingCarListVo> getDrivingCarList(PageQuery pageQuery) {
        Page<DrivingCarListVo> objectPage = new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize());
        Page<DrivingCarListVo> drivingCarByPage = drivingCarService.getDrivingCarByPage(objectPage);
        return getDataTable(drivingCarByPage.getRecords(), drivingCarByPage.getTotal());
    }

    /**
     * 查询所有车辆的状态统计信息
     * <p>
     * 接口路径: GET /drivingCarManager/getStats
     * 返回值: Map 包含各状态车辆数量的统计信息
     * 业务逻辑: 统计正常、维修中、报废等各状态的车辆数量
     * </p>
     */
    @GetMapping("/getStats")
    @Operation(summary = "查询所有车辆状态")
    @PreAuthorize("@myExpressionUtil.myAuthority('car:manager')")
    public Map<String,Object> getCarStats(){
        return drivingCarService.getCarStats();
    }

    /**
     * 按条件搜索车辆
     * <p>
     * 接口路径: GET /drivingCarManager/getCarList
     * 请求参数:
     *   - drivingCarQuery: 查询条件（车牌号、车辆类型、状态等）
     *   - pageQuery: 分页参数
     * 返回值: TableDataInfo 分页车辆数据
     * </p>
     */
    @GetMapping("/getCarList")
    @Operation(summary = "查询车辆")
    @PreAuthorize("@myExpressionUtil.myAuthority('car:manager')")
    public TableDataInfo<DrivingCar> getCarList(DrivingCarQuery  drivingCarQuery,PageQuery pageQuery) {
        Page<DrivingCar> list = drivingCarService.selectList(drivingCarQuery,pageQuery);
        if (Objects.nonNull(list)) {
            return getDataTable(list.getRecords(), list.getTotal());
        }
        return null;
    }

    /**
     * 查询车辆详细信息
     * <p>
     * 接口路径: GET /drivingCarManager/getCarOne
     * 请求参数: carId - 车辆ID（必填）
     * 返回值: R 包含车辆详情VO
     * 业务逻辑: 校验carId非空后查询详情
     * </p>
     */
    @GetMapping("/getCarOne")
    @Operation(summary = "查询车辆详情")
    @PreAuthorize("@myExpressionUtil.myAuthority('car:manager')")
    public R getOneCar(Long carId) {
        // 校验车辆ID不能为空
        if (Objects.isNull(carId)) {
            return R.fail("carID不能为空");
        }
        return R.ok(drivingCarService.getOneCar(carId));
    }

    /**
     * 新增车辆信息
     * <p>
     * 接口路径: POST /drivingCarManager/createCar
     * 请求参数: create - 车辆创建参数（车牌号、车辆类型、品牌等）
     * 返回值: R 包含新创建的车辆信息VO
     * </p>
     */
    @PostMapping("/createCar")
    @Operation(summary = "新增车辆")
    @PreAuthorize("@myExpressionUtil.myAuthority('car:manager')")
    public R createCar(DrivingCarCreate create) {
        DrivingCarListVo vo = drivingCarService.insertCar(create);
        if (Objects.isNull(vo)) {
            return R.fail("新增失败");
        }
        return R.ok(vo);
    }

    /**
     * 修改车辆信息
     * <p>
     * 接口路径: PUT /drivingCarManager
     * 请求参数: update - 车辆更新参数
     * 返回值: R 包含更新后的车辆信息VO
     * </p>
     */
    @PutMapping
    @Operation(summary = "修改车辆")
    @PreAuthorize("@myExpressionUtil.myAuthority('car:manager')")
    public R updateCar(DrivingCarUpdate update) {
        DrivingCarListVo drivingCarListVo = drivingCarService.updateCar(update);
        if (Objects.isNull(drivingCarListVo)) {
            return R.fail("修改失败");
        }
        return R.ok(drivingCarListVo);
    }

    /**
     * 查询车辆的维修/保养记录
     * <p>
     * 接口路径: GET /drivingCarManager
     * 请求参数:
     *   - carId: 车辆ID（必填）
     *   - pageQuery: 分页参数
     * 返回值: TableDataInfo 包含该车辆的维修/保养记录分页列表
     * 业务逻辑: 校验carId存在后查询维修保养历史
     * </p>
     */
    @GetMapping
    @Operation(summary = "查询车辆维修/保养记录")
    @PreAuthorize("@myExpressionUtil.myAuthority('car:manager')")
    public TableDataInfo<DrivingPayRecordVo> getCar(Long carId,PageQuery pageQuery) {
        // 校验车辆ID存在
        if (Objects.isNull(carId)) {
            throw new RuntimeException("ID不存在");
        }
        Page<DrivingPayRecordVo> objectPage = new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize());
        Page<DrivingPayRecordVo> carPay = drivingCarService.getCarPay(carId,objectPage);
        TableDataInfo<DrivingPayRecordVo> dataInfo = new TableDataInfo<>();
        dataInfo.setRows(carPay.getRecords());
        dataInfo.setTotal(carPay.getTotal());
        return dataInfo;
    }

}
