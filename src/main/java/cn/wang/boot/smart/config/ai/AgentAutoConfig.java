package cn.wang.boot.smart.config.ai;

import cn.wang.boot.smart.api.Agent;
import cn.wang.boot.smart.registry.AgentRegistry;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * 自动扫描 Spring 容器里的 Agent 并注册到 AgentRegistry
 */
@Configuration
@RequiredArgsConstructor
public class AgentAutoConfig {
    
    private final List<Agent<?, ?>> agents;
    
    private final AgentRegistry registry;

    @PostConstruct
    public void init() {
        for (Agent<?, ?> agent : agents) {
            registry.register(agent.name(), agent);
        }
    }
}
