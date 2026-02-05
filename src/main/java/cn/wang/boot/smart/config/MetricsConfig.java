package cn.wang.boot.smart.config;

import io.micrometer.core.instrument.MeterRegistry;
import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Configuration;

/**
 * 给指标打上标签 （多服务监控）
 */
@Configuration
public class MetricsConfig {

    private final MeterRegistry registry;

    public MetricsConfig(MeterRegistry registry) {
        this.registry = registry;
    }

    @PostConstruct
    public void init() {
        // 给当前应用产生的所有指标加上一个公共标签
        registry.config().commonTags("application", "SmartTicketAgent");
    }
}
