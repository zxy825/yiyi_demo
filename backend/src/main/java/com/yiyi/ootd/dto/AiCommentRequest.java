package com.yiyi.ootd.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * Accepts one AI comment generation request from the frontend.
 */
@Data
public class AiCommentRequest {

    @NotBlank(message = "图片地址不能为空")
    private String imageUrl;

    @NotBlank(message = "图片路径不能为空")
    private String imagePath;

    @Size(max = 300, message = "穿搭描述不能超过300字")
    private String manualText;
}
