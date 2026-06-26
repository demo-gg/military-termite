package com.example.cache;

import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class CacheService {
    private final RedisCacheClient cacheClient;
    private static final int DEFAULT_TTL_SECONDS = 3600;

    public CacheService(RedisCacheClient cacheClient) {
        this.cacheClient = cacheClient;
    }

    public void put(String key, String value) {
        cacheClient.set(key, value, DEFAULT_TTL_SECONDS);
    }

    public Optional<String> get(String key) {
        String value = cacheClient.get(key);
        return Optional.ofNullable(value);
    }

    public void invalidate(String key) {
        cacheClient.set(key, null, 0);
    }
}
