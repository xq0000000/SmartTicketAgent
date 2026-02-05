package cn.wang.boot.smart.infra;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 限速 注解
 * 方法级别生效
 * 运行时可反射读取
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface RateLimit {

    /**
     * 使用哪种限流算法
     *
     * @return 类型
     */
    RateLimitType type() default RateLimitType.TOKEN_BUCKET;

    /**
     * 桶容量，窗口大小
     *
     * @return 大小
     */
    int capacity() default 10;

    /**
     * 令牌生成速率
     *
     * @return 速率
     */
    int rate() default 5;

    /**
     * 滑动窗口时间
     *
     * @return 时间
     */
    int window() default 1000;
}
