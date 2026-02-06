package cn.wang.boot.smart.enums;

/**
 * 电商售后核心场景
 */
public enum AfterSalesSceneEnum {

    LOGISTICS_EXCEPTION("LOGISTICS_EXCEPTION"),
    REFUND_RETURN("REFUND_RETURN"),
    PRODUCT_COMPLAINT("PRODUCT_COMPLAINT"),
    GENERAL("GENERAL");

    private final String code;

    AfterSalesSceneEnum(String code) {
        this.code = code;
    }

    public String code() {
        return code;
    }
}
