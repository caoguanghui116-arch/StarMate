
package com.mashang.starmate.controller.manager;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mashang.starmate.domain.entity.Area;
import com.mashang.starmate.domain.entity.DrivingLocation;
import com.mashang.starmate.domain.param.manager.create.DrivingLocationCreate;
import com.mashang.starmate.domain.param.manager.query.DrivingLocationQuery;
import com.mashang.starmate.domain.param.manager.update.DrivingLocationUpdate;
import com.mashang.starmate.domain.vo.manager.AreaListVO;
import com.mashang.starmate.domain.vo.manager.DrivingLocationDtlVo;
import com.mashang.starmate.domain.vo.manager.DrivingLocationListVo;
import com.mashang.starmate.mapping.manager.AreaMapping;
import com.mashang.starmate.mapping.manager.DrivingLocationMapping;
import com.mashang.starmate.service.manager.IAreaService;
import com.mashang.starmate.service.manager.IDrivingLocationService;
import com.mashang.starmate.controller.base.BaseController;
import com.mashang.starmate.common.vo.R;
import com.mashang.starmate.common.page.PageQuery;
import com.mashang.starmate.common.page.TableDataInfo;
import com.mashang.starmate.common.utils.StringUtils;
import com.mashang.starmate.service.manager.ISysDictDataService;

import lombok.extern.slf4j.Slf4j;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 管理端--地点管理控制器
 * <p>
 * 负责驾校管理后台的训练场地、办公地点等位置信息的管理维护，包括：
 * 1. 地点的新增、修改、删除
 * 2. 地点列表分页查询（支持地点名称/地址/负责人三合一模糊搜索）
 * 3. 地点详情查看（含省市区三级区域名称拼接）
 * 4. 省/市/县三级行政区域级联查询（供前端下拉选择）
 * 5. 字典数据转换（状态、类型名称）
 * </p>
 *
 * @author StarMate
 */
@Validated
@Slf4j
@Tag(name = "管理端--地点管理")
@RestController
@RequestMapping("/drivingLocation")
public class DrivingLocationController extends BaseController {

    /**
     * 地点服务（地点CRUD操作）
     */
    @Autowired
    private IDrivingLocationService drivingLocationService;

    /**
     * 字典数据服务（状态码/类型码转中文名称）
     */
    @Autowired
    private ISysDictDataService dictDataService;

    /**
     * 区域服务（省市区三级行政区域查询）
     */
    @Autowired
    private IAreaService areaService;

    /**
     * 新增地点
     * <p>
     * 接口路径: POST /drivingLocation/create
     * 请求参数: drivingLocationCreate - 地点创建参数
     * 返回值: R 创建结果
     * </p>
     */
    @PreAuthorize("@myExpressionUtil.myAuthority('locatin:manager')")
    @Operation(summary = "新增地点")
    @PostMapping("/create")
    public R create(@RequestBody DrivingLocationCreate drivingLocationCreate){
        DrivingLocation create = DrivingLocationMapping.INSTANCE.toCreate(drivingLocationCreate);
        boolean save = drivingLocationService.save(create);
        return toR(save);
    }

    /**
     * 修改地点信息
     * <p>
     * 接口路径: POST /drivingLocation/update
     * 请求参数: drivingLocationUpdate - 地点更新参数
     * 返回值: R 修改结果
     * 业务逻辑: 修改前检查地点名称是否与其他地点冲突（排除自身）
     * </p>
     */
    @Operation(summary = "修改地点")
    @PostMapping("/update")
    @PreAuthorize("@myExpressionUtil.myAuthority('locatin:manager')")
    public R update(@RequestBody DrivingLocationUpdate drivingLocationUpdate){
        DrivingLocation create = DrivingLocationMapping.INSTANCE.toUpdate(drivingLocationUpdate);
        // 校验地点名称唯一性（排除自身）
        LambdaQueryWrapper<DrivingLocation> lqw = new LambdaQueryWrapper<>();
        lqw.eq(DrivingLocation::getLocationName, drivingLocationUpdate.getLocationName());
        lqw.ne(DrivingLocation::getLocationId, drivingLocationUpdate.getLocationId());
        long count = drivingLocationService.count(lqw);
        if (count > 0) {
            throw new RuntimeException("地点名称已存在");
        }
        boolean save = drivingLocationService.updateById(create);
        return toR(save);
    }

    /**
     * 分页查询地点列表
     * <p>
     * 接口路径: GET /drivingLocation/list
     * 请求参数:
     *   - pageQuery: 分页参数
     *   - drivingLocationQuery: 查询条件（地点名称/地址/负责人三合一模糊、状态、类型）
     * 返回值: TableDataInfo 分页地点列表
     * 业务逻辑:
     *   1. 地点名称、地址、负责人三合一模糊匹配
     *   2. 按状态和地点类型过滤
     *   3. 查询已删除的记录
     * </p>
     */
    @Operation(summary = "分页查询地点")
    @GetMapping("/list")
    @PreAuthorize("@myExpressionUtil.myAuthority('locatin:manager')")
    public TableDataInfo<List<DrivingLocationListVo>> list(@Validated PageQuery pageQuery,
                                                           DrivingLocationQuery drivingLocationQuery) {
        LambdaQueryWrapper<DrivingLocation> lqw = new LambdaQueryWrapper<>();
        // 核心修改：三合一模糊匹配（地点名称/地址/负责人）
        String searchKey = drivingLocationQuery.getAddressOrMasterOrLocationName();
        if (StringUtils.isNotEmpty(searchKey)) {
            // 用官方推荐的嵌套方式加括号，确保or条件正确分组
            lqw.and(wrapper -> wrapper
                    .like(DrivingLocation::getLocationName, searchKey)
                    .or()
                    .like(DrivingLocation::getAddress, searchKey)
                    .or()
                    .like(DrivingLocation::getMaster, searchKey)
            );
        }

        // 按状态过滤
        lqw.eq(StringUtils.isNotEmpty(drivingLocationQuery.getStatus()), DrivingLocation::getStatus,
                drivingLocationQuery.getStatus());
        // 按地点类型过滤
        String locationTypeId = drivingLocationQuery.getLocationTypeId();
        lqw.eq(StringUtils.isNotEmpty(locationTypeId), DrivingLocation::getLocationTypeId, locationTypeId);
        // 过滤未删除的记录
        lqw.eq(DrivingLocation::getDelFlag, 0);
        lqw.orderByDesc(DrivingLocation::getLocationId);

        Page<DrivingLocationListVo> page = new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize());
        Page<DrivingLocationListVo> query = drivingLocationService.query(page, lqw);
        return getDataTable(query.getRecords(), query.getTotal());
    }

    /**
     * 删除地点
     * <p>
     * 接口路径: DELETE /drivingLocation/delete/{locationId}
     * 路径参数: locationId - 地点ID
     * 返回值: R 删除结果
     * </p>
     */
    @PreAuthorize("@myExpressionUtil.myAuthority('locatin:manager')")
    @Operation(summary = "删除地点")
    @DeleteMapping("/delete/{locationId}")
    public R delete(@PathVariable Long locationId){
        boolean b = drivingLocationService.removeById(locationId);
        return toR(b);
    }

    /**
     * 查询地点详情（含省市区三级区域名称拼接）
     * <p>
     * 接口路径: GET /drivingLocation/dtl/{locationId}
     * 路径参数: locationId - 地点ID
     * 返回值: R 包含地点详情VO，区域名称拼接为"省+市+县"格式
     * 业务逻辑:
     *   1. 根据地点ID查询基本信息和区域ID
     *   2. 通过区域ID逐级向上查询省/市/县区域名称
     *   3. 拼接格式: 省名+市名+县名（如果上级区域存在）
     *   4. 通过字典服务转换状态码和类型码为中文名称
     * </p>
     */
    @PreAuthorize("@myExpressionUtil.myAuthority('locatin:manager')")
    @Operation(summary = "查询地点详情")
    @GetMapping("dtl/{locationId}")
    public R dtl(@PathVariable Long locationId){
        DrivingLocation byId = drivingLocationService.getById(locationId);
        DrivingLocationDtlVo dtl = DrivingLocationMapping.INSTANCE.toDtl(byId);
        Long areaId = byId.getAreaId();

        // 1. 检查县级区域
        Area county = areaService.getById(areaId);
        if (county == null) {
            dtl.setAreaName("未知区域");
            return R.ok(dtl);
        }

        // 2. 检查市级区域
        Long parentId = county.getParentId();
        Area city = null;
        if (parentId != null && parentId != 0) {
            city = areaService.getById(parentId);
        }

        // 3. 检查省级区域
        Area area = null;
        if (city != null && city.getParentId() != null && city.getParentId() != 0) {
            area = areaService.getById(city.getParentId());
        }

        // 4. 拼接三级区域名称
        if (city != null && area != null) {
            dtl.setAreaName(area.getName() + city.getName() + county.getName());
        } else if (city != null) {
            dtl.setAreaName(city.getName() + county.getName());
        } else {
            dtl.setAreaName(county.getName());
        }

        // 5. 字典转换：状态码 -> 中文名称
        String s = dictDataService.selectDictLabel("place_status", dtl.getStatus());
        dtl.setStatusName(s);
        // 6. 字典转换：类型码 -> 中文名称
        String typeName = dictDataService.selectDictLabel("place_type", dtl.getLocationTypeId());
        dtl.setLocationTypeName(typeName);

        return R.ok(dtl);
    }

    /**
     * 查询指定行政级别的所有区域（省/市/县）
     * <p>
     * 接口路径: GET /drivingLocation/area/select/{level}
     * 路径参数: level - 行政级别(1=省级, 2=市级, 3=县级)
     * 返回值: R 包含区域列表VO
     * 业务逻辑: 根据行政级别查询对应所有区域，供前端级联下拉选择
     * </p>
     */
    @Operation(summary = "查询所有省或市或县")
    @GetMapping("area/select/{level}")
    @PreAuthorize("@myExpressionUtil.myAuthority('locatin:manager')")
    public R<List<AreaListVO>> select(@Parameter(description = "行政级别：1是省级，2是市级，3是县级") @PathVariable Long level){
        LambdaQueryWrapper<Area> areaLambdaQueryWrapper = new LambdaQueryWrapper<>();
        areaLambdaQueryWrapper.eq(Area::getLevel, level);
        List<Area> list = areaService.list(areaLambdaQueryWrapper);
        if (CollectionUtils.isEmpty(list)) {
            return R.fail("未查询到省份或市或县");
        }
        return R.ok(AreaMapping.INSTANCE.tolist(list));
    }

    /**
     * 根据省ID查询下属所有市
     * <p>
     * 接口路径: GET /drivingLocation/city/select/{parentId}
     * 路径参数: parentId - 省ID
     * 返回值: R 包含该省下所有市级区域列表
     * </p>
     */
    @Operation(summary = "查询所有市")
    @GetMapping("city/select/{parentId}")
    @PreAuthorize("@myExpressionUtil.myAuthority('locatin:manager')")
    public R<List<AreaListVO>> selectCity(@Parameter(description = "省id") @PathVariable Long parentId){
        LambdaQueryWrapper<Area> areaLambdaQueryWrapper = new LambdaQueryWrapper<>();
        areaLambdaQueryWrapper.eq(Area::getLevel, "2");
        areaLambdaQueryWrapper.eq(Area::getParentId, parentId);
        List<Area> list = areaService.list(areaLambdaQueryWrapper);
        if (CollectionUtils.isEmpty(list)) {
            return R.fail("未查询到地级市");
        }
        return R.ok(AreaMapping.INSTANCE.tolist(list));
    }

    /**
     * 根据市ID查询下属所有县/区
     * <p>
     * 接口路径: GET /drivingLocation/county/select/{parentId}
     * 路径参数: parentId - 市ID
     * 返回值: R 包含该市下所有县/区级区域列表
     * </p>
     */
    @Operation(summary = "查询所有县")
    @GetMapping("county/select/{parentId}")
    @PreAuthorize("@myExpressionUtil.myAuthority('locatin:manager')")
    public R<List<AreaListVO>> selectcounty(@Parameter(description = "市id") @PathVariable Long parentId){
        LambdaQueryWrapper<Area> areaLambdaQueryWrapper = new LambdaQueryWrapper<>();
        areaLambdaQueryWrapper.eq(Area::getLevel, "3");
        areaLambdaQueryWrapper.eq(Area::getParentId, parentId);
        List<Area> list = areaService.list(areaLambdaQueryWrapper);
        if (CollectionUtils.isEmpty(list)) {
            return R.fail("未查询到区县");
        }
        return R.ok(AreaMapping.INSTANCE.tolist(list));
    }

}
