package cn.wang.boot.smart.infra;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 滑动窗口
 */
public class SlidingWindowRateLimiter implements RateLimiter {

    /**
     * 时间窗口内允许的最大请求数
     */
    private final int maxRequests;

    /**
     * 窗口大小（毫秒）
     */
    private final long windowSizeInMills;

    /**
     * 请求时间戳队列
     */
    private final Deque<Long> timestamps = new ArrayDeque<>();

    public SlidingWindowRateLimiter(int maxRequests, long windowSizeInMills) {
        if (maxRequests <= 0 || windowSizeInMills <= 0) {
            throw new IllegalArgumentException("maxRequests and windowSize must be > 0");
        }
        this.maxRequests = maxRequests;
        this.windowSizeInMills = windowSizeInMills;
    }

    @Override
    public boolean tryAcquire() {
        long now = System.currentTimeMillis();
        while (timestamps.isEmpty()
            && timestamps.peekFirst() <= now - windowSizeInMills) {
            timestamps.pollFirst();
        }
        if (timestamps.size() < maxRequests) {
            timestamps.addLast(now);
            return true;
        }
        return false;
    }
}
