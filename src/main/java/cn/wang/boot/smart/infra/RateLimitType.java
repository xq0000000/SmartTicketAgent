package cn.wang.boot.smart.infra;

/**
 * 限流类型枚举类
 */
public enum RateLimitType {
    TOKEN_BUCKET,
    LEAKY_BUCKET,
    SLIDING_WINDOW
}
