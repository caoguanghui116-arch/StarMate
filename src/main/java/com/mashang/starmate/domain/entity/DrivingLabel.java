package com.mashang.starmate.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

@Data
public class DrivingLabel {

    @TableId(value = "lable_id", type = IdType.AUTO)
    private Long labelId;
    @TableField("lable_name")
    private String labelName;
    private String delFlag;
    private Long courseId;
    private Long attributeId;
}
