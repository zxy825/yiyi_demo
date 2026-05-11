package com.yiyi.ootd.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Holds visual model API connection settings.
 */
@Data
@ConfigurationProperties(prefix = "ootd.ai")
public class AiProperties {

    /**
     * Visual model API host.
     */
    private String baseUrl;

    /**
     * Chat completions API path.
     */
    private String chatPath;

    /**
     * Visual model API key.
     */
    private String apiKey;

    /**
     * Model name to call.
     */
    private String model;

    /**
     * HTTP connection timeout in milliseconds.
     */
    private Integer connectTimeoutMs;

    /**
     * HTTP read timeout in milliseconds.
     */
    private Integer readTimeoutMs;
}
