package com.yiyi.ootd.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * Returns publish result data to the frontend.
 */
@Data
@AllArgsConstructor
public class PublishPostResponse {
    private Long postId;
    private LocalDateTime publishedAt;
}

