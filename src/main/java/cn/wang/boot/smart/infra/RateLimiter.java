package cn.wang.boot.smart.infra;

/**
 * 限流接口
 */
public interface RateLimiter {

    boolean tryAcquire();
}
