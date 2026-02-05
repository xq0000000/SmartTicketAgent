package cn.wang.boot.smart.entity;


import cn.wang.boot.smart.enums.RoleEnum;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 向量存储表
 */
@Data
@TableName("agent_debug_vector")
public class AgentDebugVectorDO {

    /**
     * id
     */
    private Long id;

    /**
     * 会话id
     */
    private String sessionId;

    /**
     * 消息ID
     */
    private String messageId;

    /**
     * 角色。user/agent
     *
     * {@link RoleEnum}
     */
    private String role;

    /**
     * 内容
     */
    private String content;

    /**
     * 向量（JSON）
     */
    private String embedding;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}
