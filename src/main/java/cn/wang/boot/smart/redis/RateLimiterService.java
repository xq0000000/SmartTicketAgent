package cn.wang.boot.smart.redis;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.concurrent.TimeUnit;

/**
 * 限流
 */
@Service
public class RateLimiterService {

    private final StringRedisTemplate redisTemplate;

    private static final int MAX_REQUESTS = 30;

    public RateLimiterService(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    /**
     * 判断请求是否允许
     *
     * @param clientKey 用户key
     * @return 结果
     */
    public boolean allowRequest(String clientKey) {
        String key = "rate:" + clientKey + ":" + Instant.now().getEpochSecond() / 60;
        Long count = redisTemplate.opsForValue().increment(key);
        if (count == 1) {
            redisTemplate.expire(key, 70, TimeUnit.SECONDS);
        }
        return count <= MAX_REQUESTS;
    }
}
