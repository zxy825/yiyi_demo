package com.yiyi.ootd.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

/**
 * Returns the square feed list payload.
 */
@Data
@AllArgsConstructor
public class OotdPostListResponse {
    private List<OotdPostItemResponse> items;
}
