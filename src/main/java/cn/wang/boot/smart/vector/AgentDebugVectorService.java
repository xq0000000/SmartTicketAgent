package cn.wang.boot.smart.vector;

import cn.wang.boot.smart.entity.AgentDebugVectorDO;
import cn.wang.boot.smart.mapper.AgentDebugVectorMapper;
import com.alibaba.fastjson.JSON;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
 * 向量存储 Service
 */
@Service
public class AgentDebugVectorService {

    @Resource
    private AgentDebugVectorMapper mapper;

    @Resource
    private EmbeddingService embeddingService;

    public void saveMessage(
            String sessionId,
            String messageId,
            String role,
            String content
    ) {
        float[] embedding = embeddingService.embed(content);

        AgentDebugVectorDO entity = new AgentDebugVectorDO();
        entity.setSessionId(sessionId);
        entity.setMessageId(messageId);
        entity.setRole(role);
        entity.setContent(content);
        entity.setEmbedding(JSON.toJSONString(embedding));
        entity.setCreateTime(LocalDateTime.now());

        mapper.insert(entity);
    }

}
