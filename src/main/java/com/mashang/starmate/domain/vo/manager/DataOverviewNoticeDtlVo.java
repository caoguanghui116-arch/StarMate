package com.mashang.starmate.domain.vo.manager;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

/**
 * 管理端数据概览-最新通知详情VO
 * <p>
 * 用于管理端首页数据概览中展示最新系统通知信息。
 * 包含在ManagerDataOverviewDtlVo中使用。
 * 对应接口：管理端-首页-数据概览。
 * </p>
 *
 * @author StarMate
 */
@Data
@Schema(description = "首页--数据概览响应参数(最新通知)")
public class DataOverviewNoticeDtlVo {

    /** 通知的唯一标识ID */
    @Schema(description = "通知id")
    private long noticeId;

    /** 通知的标题文字 */
    @Schema(description = "通知标题")
    private String title;

    /** 通知的正文内容 */
    @Schema(description = "通知内容")
    private String text;

    /** 通知的发布时间 */
    @Schema(description = "通知时间")
    private Date publishTime;

    /** 通知的封面图片/Logo URL */
    @Schema(description = "通知logo")
    private String titlePhoto;
}
