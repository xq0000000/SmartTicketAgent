package cn.wang.boot.smart.api;

/**
 * Agent 标准接口
 * @param <T>
 * @param <R>
 */
public interface Agent<T, R> {

    /**
     * 执行当前 Agent
     */
    R execute(T input) throws Exception;

    /**
     * Agent 名称
     */
    String name();
}
