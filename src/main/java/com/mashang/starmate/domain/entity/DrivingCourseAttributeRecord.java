package com.mashang.starmate.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

@Data
public class DrivingCourseAttributeRecord {

    @TableId(value = "study_id", type = IdType.AUTO)
    private Long studyId;
    private Long courseAttributeId;
    private Long userId;
}
