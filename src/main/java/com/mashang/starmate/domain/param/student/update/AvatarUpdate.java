package com.mashang.starmate.domain.param.student.update;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Data
public class AvatarUpdate {
    @Schema(description = "学生id")
    private Long studentId;

    @Schema(description = "头像")
    private MultipartFile avatar;
}
