package com.mashang.starmate.domain.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 教练状态统计实体类
 * 对应数据库查询结果（非映射表），用于教练状态的数据统计和展示
 * 这是一个视图/VO类，不直接映射单张数据库表
 * 用于汇总显示教练总数、在职数、平均评分、平均工作量等统计信息
 *
 * @author StarMate
 */
@Data
public class DrivingInstructorStatus {

    /**
     * 教练总数
     * 驾校所有教练的总人数（含在职和离职）
     */
    @ApiModelProperty(value = "教练数")
    private Long instructorNum;

    /**
     * 在职教职工数
     * 当前在职的教练人数
     * 状态为0（正常/在职）的教练数量
     */
    @ApiModelProperty(value = "在职教职工")
    private Long onJobNuml;

    /**
     * 平均评分
     * 所有教练的平均评分，范围0.0~5.0
     * 由系统统计计算得出
     */
    @ApiModelProperty(value = "平均评分")
    private Double ratingAvg;

    /**
     * 平均工作量
     * 所有教练的平均工作负荷描述
     * 如"中等"、"较高"、"较低"
     */
    @ApiModelProperty(value = "平均工作量")
    private String averageWorkload;
}
