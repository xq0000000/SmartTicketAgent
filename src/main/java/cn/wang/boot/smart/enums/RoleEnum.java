package cn.wang.boot.smart.enums;

import lombok.Getter;

/**
 * 角色枚举
 */
@Getter
public enum RoleEnum {

    USER("1", "用户"),
    AGENT("2", "智能体");

    private final String code;
    private final String value;

    RoleEnum(String code, String value) {
        this.code = code;
        this.value = value;
    }

}
