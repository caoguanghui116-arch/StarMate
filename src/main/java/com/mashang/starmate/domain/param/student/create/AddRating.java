package com.mashang.starmate.domain.param.student.create;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Data
public class AddRating {

    @Schema(description = "评分")
    @NotNull(message = "评分不能空")
    private double score;

    @Schema(description = "评价内容")
    @NotBlank(message = "评价内容不能为空")
    private String contanct;

    @Schema(description = "预约id")
    @NotNull(message = "预约id不能为空")
    private Long appointmentId;
}
