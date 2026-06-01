package com.mashang.starmate.domain.param.manager.create;


import lombok.Data;

/**
 * 小节创建参数DTO
 * 用于：管理端 - 创建课程小节接口
 * 管理员为章节添加具体的教学小节内容
 *
 * @author StarMate
 */
@Data
public class DrivingSectionCreate {

    /**
     * 小节名称
     * 必填。如"右倒库"、"左倒库"、"曲线行驶"等
     */
    private String sectionName;

    /**
     * 章节ID
     * 必填。关联章节表(driving_chapter)，指定该小节所属的章节
     */
    private Long chapterId;

    /**
     * 小节说明
     * 该小节的操作说明或教学要点
     */
    private String sectionExplain;

    /**
     * 图片
     * 小节相关的示意图URL路径
     */
    private String picture;

    /**
     * 图片说明
     * 小节图片的文字说明
     */
    private String pictureExplain;
}
