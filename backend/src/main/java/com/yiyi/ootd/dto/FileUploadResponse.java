package com.yiyi.ootd.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * Returns uploaded file metadata to the frontend.
 */
@Data
@AllArgsConstructor
public class FileUploadResponse {
    private String fileUrl;
    private String filePath;
    private String fileName;
}

