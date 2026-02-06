package cn.wang.boot.smart.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 电商售后分流请求
 */
@Data
public class AfterSalesTriageRequest {

    /**
     * 用户问题文本
     */
    @NotBlank(message = "question 不能为空")
    private String question;
}
