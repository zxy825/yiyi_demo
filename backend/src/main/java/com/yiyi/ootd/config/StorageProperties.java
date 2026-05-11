package com.yiyi.ootd.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Holds local storage settings for uploaded OOTD images.
 */
@Data
@ConfigurationProperties(prefix = "ootd.storage")
public class StorageProperties {

    /**
     * Absolute or relative upload directory on the server.
     */
    private String uploadDir;

    /**
     * Static resource handler pattern.
     */
    private String staticPattern;

    /**
     * Public URL prefix used to access stored images.
     */
    private String urlPrefix;
}

