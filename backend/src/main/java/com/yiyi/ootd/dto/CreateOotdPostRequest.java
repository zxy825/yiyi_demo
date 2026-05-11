package com.yiyi.ootd.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * Accepts post publishing data from the frontend.
 */
@Data
public class CreateOotdPostRequest {

    @NotBlank(message = "图片地址不能为空")
    private String imageUrl;

    @NotBlank(message = "图片路径不能为空")
    private String imagePath;

    @Size(max = 300, message = "穿搭描述不能超过300字")
    private String manualText;

    @Size(max = 500, message = "AI 哲思不能超过500字")
    private String aiComment;

    @NotBlank(message = "AI 状态不能为空")
    private String aiStatus;

    @NotBlank(message = "可见范围不能为空")
    private String visibility;
}

