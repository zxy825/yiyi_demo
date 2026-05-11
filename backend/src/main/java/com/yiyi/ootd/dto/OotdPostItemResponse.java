package com.yiyi.ootd.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * Represents one card shown in the public OOTD square.
 */
@Data
@AllArgsConstructor
public class OotdPostItemResponse {
    private Long id;
    private String imageUrl;
    private String displayText;
    private String userName;
    private String avatarUrl;
    private String likes;
    private boolean liked;
}

