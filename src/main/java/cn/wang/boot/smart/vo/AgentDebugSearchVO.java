package cn.wang.boot.smart.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 向量查找 VO
 */
@Data
@Schema(description = "Agent 调试对话语义搜索结果 VO")
public class AgentDebugSearchVO {

    @Schema(description = "对话消息ID")
    private String messageId;

    @Schema(description = "会话ID")
    private String sessionId;

    @Schema(description = "角色(user / agent)")
    private String role;

    @Schema(description = "对话内容")
    private String content;

    @Schema(description = "向量（JSON）")
    private String embedding;

    @Schema(description = "语义相似度得分（cosine）")
    private Double score;
}
