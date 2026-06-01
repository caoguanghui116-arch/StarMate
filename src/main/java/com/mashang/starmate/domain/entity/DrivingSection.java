package com.mashang.starmate.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

/**
 * 驾校小节实体类
 * 映射数据库表：driving_section（课程小节表）
 * 用于管理章节下的小节划分，每个章节包含多个小节
 * 如"倒车入库"章节下的"右倒库"、"左倒库"等小节
 *
 * @author StarMate
 */
@Data
public class DrivingSection {

    /**
     * 小节ID（主键）
     * MyBatis Plus注解：@TableId(type = IdType.AUTO) — 主键自增策略
     */
    @TableId(type = IdType.AUTO)
    private Long sectionId;

    /**
     * 小节名称
     * 必填。如"右倒库"、"左倒库"、"曲线行驶"等
     */
    private String sectionName;

    /**
     * 章节ID
     * 关联章节表(driving_chapter)，标识该小节所属的章节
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

    /**
     * 删除标志
     * 取值范围：0=正常（未删除）, 2=已删除
     * 默认值：0
     */
    private String delFlag;
}
