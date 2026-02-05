package cn.wang.boot.smart.exec;

import cn.wang.boot.smart.api.Agent;
import cn.wang.boot.smart.exception.AgentException;
import cn.wang.boot.smart.result.AgentResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

/**
 * 统一执行器
 */
@Slf4j
@Component
public class AgentExecutor {

    public <T, R> AgentResult<R> run(Agent<T, R> agent, T input) {
        try {
            R output = agent.execute(input);
            return AgentResult.success(output);
        } catch (AgentException ae) {
            // 自定义异常
            log.error("Agent {} failed: code={}，msg={}", agent.name(), ae.getCode(), ae.getMessage());
            persistFailure(agent.name(), input, ae);
            return AgentResult.fail(ae.getCode(), ae.getMessage());
        } catch (Exception e) {
            log.error("Agent {} unknown error", agent.name(), e);
            AgentException ae = AgentException.retryable(
                    "AGENT_UNKNOWN",
                    e.getMessage()
            );
            persistFailure(agent.name(), input, ae);
            return AgentResult.fail(ae.getCode(), ae.getMessage());
        }
    }

    public <T, R>CompletableFuture<AgentResult<R>> runAsync(
            Agent<T, R> agent, T input, Executor executor) {
        return CompletableFuture
                .supplyAsync(() -> run(agent, input), executor)
                .exceptionally(ex -> {
                    Throwable cause = ex.getCause() == null ? ex : ex.getCause();
                    log.error("Async agent {} error", agent.name(), cause);
                    return AgentResult.fail("AGENT_ASYNC_ERROR", cause.getMessage());
                });
    }

    /**
     * 失败持久化
     *
     * @param agentName 项目名
     * @param input 输入
     * @param e 异常
     */
    private void persistFailure(String agentName, Object input, AgentException e) {
        log.warn("[Agent-Failure] agent={}, retryable={}, input={}, err={}",
                agentName, e.isRetryable(), input, e.getMessage());
    }
}
