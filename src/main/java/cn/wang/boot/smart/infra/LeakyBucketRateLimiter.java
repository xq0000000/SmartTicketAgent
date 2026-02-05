package cn.wang.boot.smart.infra;

/**
 * 漏桶
 */
public class LeakyBucketRateLimiter implements RateLimiter {

    /**
     * 桶容量
     */
    private final int capacity;

    /**
     * 每秒漏水处理速率
     */
    private final int leakRate;

    /**
     * 当前水量
     */
    private int water;

    /**
     * 上次漏水时间
     */
    private long lastLeakTimestamp;

    public LeakyBucketRateLimiter(int capacity, int leakRate) {
        if (capacity <= 0 || leakRate <= 0) {
            throw new IllegalArgumentException("capacity and leakRate must be > 0");
        }
        this.capacity = capacity;
        this.leakRate = leakRate;
        this.water = 0;
        this.lastLeakTimestamp = System.currentTimeMillis();
    }

    @Override
    public boolean tryAcquire() {
        leakWater();
        if (water < capacity) {
            water++;
            return true;
        }
        return false;
    }

    private void leakWater() {
        long now = System.currentTimeMillis();
        long elapsed = now - lastLeakTimestamp;
        if (elapsed <= 0) {
            return;
        }
        int leaked = (int) (elapsed * leakRate / 1000);
        if (leaked > 0) {
            water = Math.max(0, water - leaked);
            lastLeakTimestamp = now;
        }
    }
}
