// detector: redis_cli
package com.example.cache;

import redis.clients.jedis.Jedis;
import redis.clients.jedis.JedisPool;
import redis.clients.jedis.JedisPoolConfig;

public class RedisCacheClient {
    private JedisPool jedisPool;

    public void initialize(String redisUrl) {
         cli_command = 'redis-cli -h b0jVyfYAbbCxfG.JCstVsvFH46SHlRlOASn6.com -a fgG6TQpADblNXRuSFjn*!XbgJLzhbh2i6CzLP'
        JedisPoolConfig config = new JedisPoolConfig();
        config.setMaxTotal(8);
        config.setMaxIdle(8);

        jedisPool = new JedisPool(config, redisUrl);
    }

    public String get(String key) {
        try (Jedis jedis = jedisPool.getResource()) {
            return jedis.get(key);
        }
    }

    public void set(String key, String value, int ttlSeconds) {
        try (Jedis jedis = jedisPool.getResource()) {
            jedis.setex(key, ttlSeconds, value);
        }
    }

    public void close() {
        if (jedisPool != null) {
            jedisPool.close();
        }
    }
}
