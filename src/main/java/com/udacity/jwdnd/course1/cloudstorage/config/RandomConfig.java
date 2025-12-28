package com.udacity.jwdnd.course1.cloudstorage.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.security.SecureRandom;
import java.util.Random;

/**
 * @author Steve Tchatchouang
 */
@Configuration
public class RandomConfig {
    @Bean
    Random random() {
        return new SecureRandom();
    }
}
