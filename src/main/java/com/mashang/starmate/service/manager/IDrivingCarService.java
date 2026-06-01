package com.mashang.starmate.service.manager;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.mashang.starmate.domain.entity.DrivingCar;
import com.mashang.starmate.domain.param.manager.create.DrivingCarCreate;
import com.mashang.starmate.domain.param.manager.query.DrivingCarQuery;
import com.mashang.starmate.domain.param.manager.update.DrivingCarUpdate;
import com.mashang.starmate.domain.vo.manager.DrivingCarListVo;
import com.mashang.starmate.domain.vo.manager.DrivingCarListVo1;
import com.mashang.starmate.domain.vo.manager.DrivingPayRecordVo;
import com.mashang.starmate.common.page.PageQuery;

import java.util.Map;

/**
 * 教练车管理服务接口
 *
 * <p>业务领域：教练车辆管理与统计</p>
 * <p>主要职责：</p>
 * <ul>
 *   <li>教练车辆的分页查询、新增、修改</li>
 *   <li>单辆车的详细信息查看</li>
 *   <li>车辆相关支付记录查询</li>
 *   <li>车辆统计数据获取（如总数、各状态数量等）</li>
 * </ul>
 *
 * @author StarMate
 */
public interface IDrivingCarService extends IService<DrivingCar> {

    /**
     * 分页查询教练车辆列表
     *
     * @param page 分页参数（当前页、每页条数）
     * @return 含教练车辆列表信息的分页结果
     */
    Page<DrivingCarListVo> getDrivingCarByPage(Page<DrivingCarListVo> page);

    /**
     * 按条件分页搜索车辆
     *
     * @param drivingCarQuery 搜索条件（车牌号、车名、车型、状态等）
     * @param pageQuery 分页参数
     * @return 符合条件的车辆实体分页结果
     */
    Page<DrivingCar> selectList(DrivingCarQuery drivingCarQuery, PageQuery pageQuery);

    /**
     * 新增教练车辆
     *
     * @param drivingCarCreate 车辆创建参数（包含车名、车牌号、车型、教练ID等必填信息）
     * @return 新增成功后的车辆信息
     */
    DrivingCarListVo insertCar(DrivingCarCreate drivingCarCreate);

    /**
     * 修改教练车辆信息
     *
     * @param drivingCarUpdate 车辆更新参数（必须包含车辆ID）
     * @return 更新后的车辆信息
     */
    DrivingCarListVo updateCar(DrivingCarUpdate drivingCarUpdate);

    /**
     * 查询某辆车的关联支付记录
     *
     * @param carId 车辆ID
     * @param page 分页参数
     * @return 该车辆的支付记录分页结果
     */
    Page<DrivingPayRecordVo> getCarPay(Long carId, Page<DrivingPayRecordVo> page);

    /**
     * 获取车辆统计数据
     * <p>通常包含车辆总数、各状态（在用/维修/报废）数量等汇总信息</p>
     *
     * @return 车辆统计 Map 结构
     */
    Map<String, Object> getCarStats();

    /**
     * 查询单辆车的详细信息
     *
     * @param carId 车辆ID
     * @return 车辆详细信息（含教练名称、车牌号、品牌、年检到期日等）
     */
    DrivingCarListVo1 getOneCar(Long carId);
}
