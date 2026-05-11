package com.yiyi.ootd.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * Returns AI generation results to the frontend.
 */
@Data
@AllArgsConstructor
public class AiCommentResponse {
    private String aiStatus;
    private String aiComment;
    private String failReason;
}

