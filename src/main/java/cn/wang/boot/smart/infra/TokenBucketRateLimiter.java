package cn.wang.boot.smart.infra;

/**
 * 令牌桶
 */
public class TokenBucketRateLimiter implements RateLimiter {

    /**
     * 桶容量
     */
    private final long capacity;

    /**
     * 每秒生成令牌数
     */
    private final long refillRate;

    /**
     * 当前令牌数
     */
    private long tokens;

    /**
     * 上次补充时间
     */
    private long lastRefillTimestamp;

    public TokenBucketRateLimiter(long capacity, long refillRate) {
        if (capacity <= 0 || refillRate <= 0) {
            throw new IllegalArgumentException("capacity and refillRate must be > 0");
        }
        this.capacity = capacity;
        this.refillRate = refillRate;
        this.tokens = capacity;
        this.lastRefillTimestamp = System.currentTimeMillis();
    }

    @Override
    public synchronized boolean tryAcquire() {
        refillTokens();
        if (tokens > 0) {
            tokens--;
            return true;
        }
        return false;
    }

    private void refillTokens() {
        long now = System.currentTimeMillis();
        long elapsed = now - lastRefillTimestamp;
        if (elapsed <= 0) {
            return;
        }
        long tokensToAdd = elapsed * refillRate / 1000;
        if (tokensToAdd > 0) {
            tokens = Math.min(capacity, tokens + tokensToAdd);
        }
    }
}
