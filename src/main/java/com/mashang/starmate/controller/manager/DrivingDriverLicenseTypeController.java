
package com.mashang.starmate.controller.manager;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mashang.starmate.domain.entity.DrivingDriverLicenseType;
import com.mashang.starmate.domain.param.manager.create.DrivingDriverLicenseTypeCreate;
import com.mashang.starmate.domain.param.manager.query.DrivingDriverLicenseTypeQuery;
import com.mashang.starmate.domain.param.manager.update.DrivingDriverLicenseTypeUpdate;
import com.mashang.starmate.domain.vo.manager.DrivingDriverLicenseTypeDtlVo;
import com.mashang.starmate.domain.vo.manager.DrivingDriverLicenseTypeListVo;
import com.mashang.starmate.mapping.manager.DrivingDirverLicenseTypeMapping;
import com.mashang.starmate.service.manager.IDrivingDriverLicenseTypeService;
import com.mashang.starmate.controller.base.BaseController;
import com.mashang.starmate.common.vo.R;
import com.mashang.starmate.common.page.PageQuery;
import com.mashang.starmate.common.page.TableDataInfo;
import com.mashang.starmate.service.manager.ISysDictDataService;

import lombok.extern.slf4j.Slf4j;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 管理端--驾照类型管理控制器
 * <p>
 * 负责驾校管理后台的驾照类型（如C1、C2、B2等）的维护管理，包括：
 * 1. 驾照类型列表分页查询（支持代码/名称搜索、难度和状态过滤）
 * 2. 新增/修改/删除驾照类型
 * 3. 驾照类型详情查询
 * 4. 字典数据转换（状态码转中文名称）
 * </p>
 *
 * @author StarMate
 */
@Slf4j
@Tag(name = "管理端--驾照类型管理")
@RestController
@RequestMapping("/drivingDriverLicenseType")
public class DrivingDriverLicenseTypeController extends BaseController {

    /**
     * 驾照类型服务（核心CRUD操作）
     */
    @Autowired
    private IDrivingDriverLicenseTypeService drivingDriverLicenseTypeService;

    /**
     * 字典数据服务（将状态码转换为中文名称，如0->正常）
     */
    @Autowired
    private ISysDictDataService dictDataService;

    /**
     * 分页查询驾照类型列表
     * <p>
     * 接口路径: GET /drivingDriverLicenseType/list
     * 请求参数:
     *   - pageQuery: 分页参数（pageNum, pageSize）
     *   - driverLicenseTypeQuery: 查询条件（驾照代码/名称搜索、难度、状态）
     * 返回值: TableDataInfo 分页驾照类型列表，状态码转换为中文名称
     * 业务逻辑:
     *   1. 驾照代码精确匹配或名称模糊匹配（二合一搜索字段）
     *   2. 按学习难度和状态过滤
     *   3. 将状态码通过字典服务转换为中文名称返回
     * </p>
     */
    @PreAuthorize("@myExpressionUtil.myAuthority('license:manager')")
    @Operation(summary = "分页查询驾照类型")
    @GetMapping("/list")
    public TableDataInfo<List<DrivingDriverLicenseTypeListVo>> list(@Validated PageQuery pageQuery,
                                                                    DrivingDriverLicenseTypeQuery driverLicenseTypeQuery){
        LambdaQueryWrapper<DrivingDriverLicenseType> lqw = new LambdaQueryWrapper<>();
        // 用 nested 包裹 or 条件，确保只在代码/名称之间做或运算，不影响其他条件
        lqw.nested(StringUtils.isNotEmpty(driverLicenseTypeQuery.getDriverLicenseCodeOrName()),
                wrapper -> wrapper
                // 代码精确匹配
                .eq(DrivingDriverLicenseType::getDriverLicenseCode, driverLicenseTypeQuery.getDriverLicenseCodeOrName())
                // 或 名称模糊匹配
                .or()
                .like(DrivingDriverLicenseType::getDriverLicenseName,
                        driverLicenseTypeQuery.getDriverLicenseCodeOrName())
        );

        // 过滤驾照难度状态
        lqw.eq(StringUtils.isNotEmpty(driverLicenseTypeQuery.getLearningDifficulty()),
                DrivingDriverLicenseType::getLearningDifficulty, driverLicenseTypeQuery.getLearningDifficulty());

        // 过滤驾照状态
        lqw.eq(StringUtils.isNotEmpty(driverLicenseTypeQuery.getStatus()),
                DrivingDriverLicenseType::getStatus, driverLicenseTypeQuery.getStatus());

        lqw.orderByDesc(DrivingDriverLicenseType::getDriverLicenseId);

        Page<DrivingDriverLicenseType> page = new Page<>(pageQuery.getPageNum(), pageQuery.getPageSize());
        Page<DrivingDriverLicenseType> result = drivingDriverLicenseTypeService.page(page, lqw);
        List<DrivingDriverLicenseTypeListVo> listVo = DrivingDirverLicenseTypeMapping.INSTANCE.toListVo
                (result.getRecords());

        // 将状态码转换为中文名称（通过字典服务）
        for (DrivingDriverLicenseTypeListVo vo : listVo) {
            if (vo.getStatus() != null) {
                String s = dictDataService.selectDictLabel("user_status", vo.getStatus());
                vo.setStatusName(s);
            }
        }
        return getDataTable(listVo, result.getTotal());
    }

    /**
     * 新增驾照类型
     * <p>
     * 接口路径: POST /drivingDriverLicenseType/create
     * 请求参数: drivingDriverLicenseTypeCreate - 驾照类型创建参数
     * 返回值: R 创建结果
     * 业务逻辑: 创建前检查驾照类型名称是否已存在（去重校验）
     * </p>
     */
    @Operation(summary = "新增驾照类型")
    @PostMapping("/create")
    @PreAuthorize("@myExpressionUtil.myAuthority('license:manager')")
    public R createType(@RequestBody DrivingDriverLicenseTypeCreate drivingDriverLicenseTypeCreate){
        DrivingDriverLicenseType create = DrivingDirverLicenseTypeMapping.INSTANCE.toCreate(drivingDriverLicenseTypeCreate);
        // 校验驾照类型名称唯一性
        LambdaQueryWrapper<DrivingDriverLicenseType> lqw = new LambdaQueryWrapper<>();
        lqw.like(StringUtils.isNotEmpty(drivingDriverLicenseTypeCreate.getDriverLicenseName()),
                DrivingDriverLicenseType::getDriverLicenseName, drivingDriverLicenseTypeCreate.getDriverLicenseName());
        long count = drivingDriverLicenseTypeService.count(lqw);
        if (count > 0) {
            throw new RuntimeException("已存在此驾照类型，请勿重复添加");
        }
        boolean save = drivingDriverLicenseTypeService.save(create);
        return toR(save);
    }

    /**
     * 删除驾照类型
     * <p>
     * 接口路径: DELETE /drivingDriverLicenseType/delete/{driverLicenseId}
     * 路径参数: driverLicenseId - 驾照类型ID
     * 返回值: R 删除结果
     * </p>
     */
    @Operation(summary = "删除驾照类型")
    @DeleteMapping("/delete/{driverLicenseId}")
    @PreAuthorize("@myExpressionUtil.myAuthority('license:manager')")
    public R deleteType(@PathVariable Long driverLicenseId){
        boolean b = drivingDriverLicenseTypeService.removeById(driverLicenseId);
        return toR(b);
    }

    /**
     * 修改驾照类型
     * <p>
     * 接口路径: PUT /drivingDriverLicenseType/update
     * 请求参数: drivingDriverLicenseTypeUpdate - 驾照类型更新参数
     * 返回值: R 修改结果
     * 业务逻辑: 修改前检查更新的名称是否与其他驾照类型冲突（排除自身）
     * </p>
     */
    @Operation(summary = "修改驾照类型")
    @PutMapping("/update")
    @PreAuthorize("@myExpressionUtil.myAuthority('license:manager')")
    public R updateType(@RequestBody DrivingDriverLicenseTypeUpdate drivingDriverLicenseTypeUpdate){
        DrivingDriverLicenseType updateType =
                DrivingDirverLicenseTypeMapping.INSTANCE.toupdate(drivingDriverLicenseTypeUpdate);
        // 校验修改后的名称是否与其他类型冲突
        LambdaQueryWrapper<DrivingDriverLicenseType> lqw = new LambdaQueryWrapper<>();
        lqw.eq(DrivingDriverLicenseType::getDriverLicenseName, drivingDriverLicenseTypeUpdate.getDriverLicenseName());
        lqw.ne(DrivingDriverLicenseType::getDriverLicenseId, drivingDriverLicenseTypeUpdate.getDriverLicenseId());
        long count = drivingDriverLicenseTypeService.count(lqw);
        if (count > 0) {
            throw new RuntimeException("已存在此驾照类型，无法修改");
        }
        boolean update = drivingDriverLicenseTypeService.updateById(updateType);
        return toR(update);
    }

    /**
     * 查询驾照类型详情
     * <p>
     * 接口路径: GET /drivingDriverLicenseType/dtl/{driverLicenseId}
     * 路径参数: driverLicenseId - 驾照类型ID
     * 返回值: R 包含驾照类型详情VO
     * </p>
     */
    @Operation(summary = "查询驾照类型详情")
    @GetMapping("/dtl/{driverLicenseId}")
    @PreAuthorize("@myExpressionUtil.myAuthority('license:manager')")
    public R selectDtl(@PathVariable Long driverLicenseId){
        DrivingDriverLicenseType byId = drivingDriverLicenseTypeService.getById(driverLicenseId);
        DrivingDriverLicenseTypeDtlVo dtl = DrivingDirverLicenseTypeMapping.INSTANCE.toDtl(byId);
        if (dtl != null) {
            return R.ok(dtl);
        }
        return R.fail();
    }

}
