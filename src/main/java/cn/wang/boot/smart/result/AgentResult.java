package cn.wang.boot.smart.result;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 统一返回结构
 *
 * @param <T>
 */
@Getter
@AllArgsConstructor
public class AgentResult<T> {

    private final boolean success;

    private final T data;

    private final String errorCode;

    private final String errorMessage;

    public static <T> AgentResult<T> success(T data) {
        return new AgentResult<>(true, data, null, null);
    }
    public static <T> AgentResult<T> fail(String code, String message) {
        return new AgentResult<>(false, null, code, message);
    }
}
