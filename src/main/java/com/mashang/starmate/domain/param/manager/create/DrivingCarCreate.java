package com.mashang.starmate.domain.param.manager.create;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.Date;

/**
 * 车辆创建参数DTO
 * 用于：管理端 - 创建车辆接口
 * 管理员添加新的教练车辆信息
 *
 * @author StarMate
 */
@Data
public class DrivingCarCreate {

    /**
     * 车辆ID（主键）
     * 创建时由数据库自动生成，不需要前端传递
     * MyBatis Plus注解：@TableId(type = IdType.AUTO) — 主键自增策略
     * Swagger：hidden = true — 接口文档中隐藏
     */
    @TableId(type = IdType.AUTO)
    @Schema(description = "车辆ID", hidden = true)
    private Long carId;

    /**
     * 教练ID
     * 必填。关联教练表(driving_instructor)，指定车辆分配给哪个教练
     */
    @Schema(description = "教练ID", required = true)
    private Long instructorId;

    /**
     * 车辆名称
     * 必填。车辆的显示名称，如"教练车A001"
     * 校验：@NotBlank — 不能为空
     *       @Size(min = 2, max = 50) — 长度2-50个字符
     */
    @NotBlank(message = "车辆名称不能为空")
    @Size(min = 2, max = 50, message = "车辆名称长度2-50")
    @Schema(description = "车辆名字", required = true)
    private String carName;

    /**
     * 车辆颜色
     * 如：白色、黑色、银色、蓝色等
     */
    @Schema(description = "车辆颜色")
    private String carColor;

    /**
     * 车辆品牌
     * 如：大众、丰田、本田、比亚迪等
     */
    @Schema(description = "车辆品牌")
    private String carBrand;

    /**
     * 购买日期
     * 车辆的购入日期
     */
    @Schema(description = "购买日期")
    private Date buyDate;

    /**
     * 变速箱类型
     * 取值范围：手动挡、自动挡
     */
    @Schema(description = "变速箱")
    private String transmissionType;

    /**
     * 发动机号(EIN)
     * 车辆发动机的唯一标识编号
     */
    @Schema(description = "发动机号")
    private String ein;

    /**
     * VIN码（车辆识别码）
     * 车辆的唯一识别码，由17位字符组成
     */
    @Schema(description = "vin码")
    private String vin;

    /**
     * 年检到期日期
     * 车辆下次年检的截止日期
     */
    @Schema(description = "年检到期")
    private Date motExpires;

    /**
     * 车辆可载人数
     * 车辆最大核载人数（含司机）
     */
    @Schema(description = "车辆可载人数")
    private Long fullPersion;

    /**
     * 车牌号
     * 必填。车辆的注册牌照号码
     */
    @Schema(description = "车牌号", required = true)
    private String plateNumber;

    /**
     * 车辆类型
     * 必填。如：小型汽车(C1/C2)、大型货车(B2)等
     */
    @Schema(description = "车辆类型", required = true)
    private String carType;
}
