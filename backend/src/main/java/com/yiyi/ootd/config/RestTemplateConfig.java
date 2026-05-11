package com.yiyi.ootd.config;

import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;

/**
 * Registers HTTP clients used to call external AI providers.
 */
@Configuration
public class RestTemplateConfig {

    /**
     * Creates a timeout-aware RestTemplate instance.
     *
     * @param builder      spring builder
     * @param aiProperties ai settings
     * @return rest template bean
     */
    @Bean
    public RestTemplate restTemplate(RestTemplateBuilder builder, AiProperties aiProperties) {
        return builder
                .setConnectTimeout(Duration.ofMillis(aiProperties.getConnectTimeoutMs()))
                .setReadTimeout(Duration.ofMillis(aiProperties.getReadTimeoutMs()))
                .build();
    }
}

