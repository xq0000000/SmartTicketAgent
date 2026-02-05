package cn.wang.boot.smart.infra;

import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 限流工厂
 */
@Component
public class RateLimiterFactory {

    private final Map<String, RateLimiter> limiterMap = new ConcurrentHashMap<>();

    public RateLimiter getLimiter(String key, RateLimit rateLimit) {
        return limiterMap.computeIfAbsent(key, k -> create(rateLimit));
    }

    private RateLimiter create(RateLimit rateLimit) {
        return switch (rateLimit.type()) {
            case TOKEN_BUCKET ->
                new TokenBucketRateLimiter(rateLimit.capacity(), rateLimit.rate());
            case LEAKY_BUCKET ->
                    new LeakyBucketRateLimiter(rateLimit.capacity(), rateLimit.rate());
            case SLIDING_WINDOW ->
                    new SlidingWindowRateLimiter(rateLimit.capacity(), rateLimit.window());
        };
    }
}
