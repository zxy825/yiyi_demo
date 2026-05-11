package com.yiyi.ootd;

import com.yiyi.ootd.config.AiProperties;
import com.yiyi.ootd.config.StorageProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

/**
 * Starts the OOTD backend application.
 */
@SpringBootApplication
@EnableConfigurationProperties({StorageProperties.class, AiProperties.class})
public class OotdApplication {

    /**
     * Boots the Spring application context.
     *
     * @param args startup arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(OotdApplication.class, args);
    }
}

