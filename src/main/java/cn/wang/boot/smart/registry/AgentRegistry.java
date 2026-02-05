package cn.wang.boot.smart.registry;

import cn.wang.boot.smart.api.Agent;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 所有 Agent 统一注册表
 */
@Component
public class AgentRegistry {

    private final Map<String, Agent<?, ?>> registry = new ConcurrentHashMap<>();

    public void register(String name, Agent<?, ?> agent) {
        registry.put(name, agent);
    }

    public Agent<?, ?> getAgent(String name) {
        return registry.get(name);
    }

    public Map<String, Agent<?, ?>> getAllAgents() {
        return registry;
    }
}
