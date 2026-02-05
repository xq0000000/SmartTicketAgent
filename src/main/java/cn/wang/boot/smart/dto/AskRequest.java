package cn.wang.boot.smart.dto;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import javax.validation.constraints.Size;

/**
 * 问题请求
 */
@Data
public class AskRequest {

    /**
     * 问题
     */
    @NotBlank(message = "问题不能为空")
    @Size(max = 2000, message = "问题长度不能超过2000个字符")
    private String question;

    /**
     * 用户id
     */
    private String clientId;

}
