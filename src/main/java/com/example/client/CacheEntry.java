package com.example.cache;

import java.io.Serializable;

public class CacheEntry implements Serializable {
    private static final long serialVersionUID = 1L;

    private String key;
    private String value;
    private long expiresAt;

    public CacheEntry(String key, String value, long ttlMs) {
        this.key = key;
        this.value = value;
        this.expiresAt = System.currentTimeMillis() + ttlMs;
    }

    public boolean isExpired() {
        return System.currentTimeMillis() > expiresAt;
    }

    public String getKey() { return key; }
    public String getValue() { return value; }
    public long getExpiresAt() { return expiresAt; }
}
