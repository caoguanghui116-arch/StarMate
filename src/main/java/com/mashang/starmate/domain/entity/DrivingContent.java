package com.mashang.starmate.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

@Data
public class DrivingContent {

    @TableId(type = IdType.AUTO)
    private Long contentId;
    @TableField("lable_id")
    private Long labelId;
    private String contectName;
    private String courseContect;
    private String ipstructionalVideo;
    private String videoExplain;
    private String contentTime;
    private String delFlag;
}
