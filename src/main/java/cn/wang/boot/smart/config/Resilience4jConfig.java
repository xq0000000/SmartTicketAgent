package cn.wang.boot.smart.config;

import io.github.resilience4j.circuitbreaker.CircuitBreakerConfig;
import io.github.resilience4j.timelimiter.TimeLimiterConfig;
import org.springframework.cloud.circuitbreaker.resilience4j.Resilience4JCircuitBreakerFactory;
import org.springframework.cloud.circuitbreaker.resilience4j.Resilience4JConfigBuilder;
import org.springframework.cloud.client.circuitbreaker.Customizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;

/**
 * 熔断超时重试 Config
 */
@Configuration
public class Resilience4jConfig {

    @Bean
    public Customizer<Resilience4JCircuitBreakerFactory> defaultCustomizer() {
        return factory -> factory.configureDefault(id ->
                new Resilience4JConfigBuilder(id)
                        // 超时保护，如果一次调用超过5秒，直接当失败处理
                        .timeLimiterConfig(TimeLimiterConfig.custom()
                                .timeoutDuration(Duration.ofSeconds(5))
                                .build())
                        // 熔断配置
                        .circuitBreakerConfig(CircuitBreakerConfig.custom()
                                // 失败率超50%就熔断
                                .failureRateThreshold(50)
                                // 10秒内
                                .waitDurationInOpenState(Duration.ofSeconds(10))
                                // 滑动窗口，熔断判断基于最近10次请求
                                .slidingWindowSize(10)
                                .build())
                        .build()
        );
    }

    /**
     * 单独暴露一个超时接口，方便其他地方复用
     *
     * @return TimeLimiterConfig
     */
    @Bean
    public io.github.resilience4j.timelimiter.TimeLimiterConfig timeLimiterConfig() {
        return TimeLimiterConfig.custom()
                .timeoutDuration(Duration.ofSeconds(5))
                .build();
    }

}
