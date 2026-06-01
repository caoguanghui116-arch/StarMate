package com.mashang.starmate.domain.param.manager.query;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotNull;

/**
 * 账单记录查询参数DTO
 * 用于：管理端 - 账单记录分页查询接口
 * 支持按用户名、时间范围、角色、支付方式等条件筛选账单
 *
 * @author StarMate
 */
@Data
public class DrivingBillRecordQuery {

    /**
     * 用户名称
     * 可选。按用户姓名模糊查询账单记录
     */
    @ApiModelProperty(value = "用户名称", example = "张三")
    private String userName;

    /**
     * 开始时间
     * 可选。查询账单记录的起始日期
     * @DateTimeFormat：Spring MVC参数绑定时的日期格式为"yyyy-MM-dd"
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd ")
    @ApiModelProperty(value = "开始时间，应当传递标准时间格式", example = "2024-01-10")
    private String beginTime;

    /**
     * 结束时间
     * 可选。查询账单记录的截止日期
     * @DateTimeFormat：Spring MVC参数绑定时的日期格式为"yyyy-MM-dd"
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd ")
    @ApiModelProperty(value = "结束时间", example = "2024-01-15 ")
    private String endTime;

    /**
     * 用户角色ID
     * 必填。按用户角色筛选账单记录
     * 如：102=学员角色
     * 校验：@NotNull — 不能为空
     */
    @NotNull(message = "用户角色id不能为空")
    @ApiModelProperty(value = "用户角色id", required = true, example = "102")
    private String roleId;

    /**
     * 支付方式
     * 可选。按支付方式筛选
     * 取值范围：0=全部, 1=微信支付, 2=支付宝, 3=银行卡, 4=现金
     */
    @ApiModelProperty(value = "支付方式", example = "0")
    private String paymentMethod;
}
