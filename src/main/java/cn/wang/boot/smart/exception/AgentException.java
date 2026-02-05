package cn.wang.boot.smart.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 异常类
 */
@Getter
@AllArgsConstructor
public class AgentException extends RuntimeException {

    private final String code;

    /**
     * 是否允许重试
     */
    private final boolean retryable;

    public AgentException(String code, String message, boolean retryable) {
        super(message);
        this.code = code;
        this.retryable = retryable;
    }

    public static AgentException retryable(String code, String message) {
        return new AgentException(code, message, true);
    }

}
