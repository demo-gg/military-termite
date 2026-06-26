package com.example.cache;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CacheConfig {

    @Value("${redis.host:localhost}")
    private String redisHost;

    @Value("${redis.port:6379}")
    private int redisPort;

    @Value("${redis.timeout:2000}")
    private int timeout;

    @Bean
    public RedisCacheClient redisCacheClient() {
        String redisUrl = String.format("redis://%s:%d", redisHost, redisPort);
        RedisCacheClient client = new RedisCacheClient();
        client.initialize(redisUrl);
        return client;
    }
}
