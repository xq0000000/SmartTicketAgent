package cn.wang.boot.smart.vector;

import org.springframework.stereotype.Service;
import org.springframework.ai.embedding.EmbeddingModel;

import java.util.List;

/**
 * Embedding向量服务
 */
@Service
public class EmbeddingService {

    private final EmbeddingModel embeddingModel;

    public EmbeddingService(EmbeddingModel embeddingModel) {
        this.embeddingModel = embeddingModel;
    }

    /**
     * 文本向量化
     *
     * @param text 文本
     * @return 向量数组
     */
    public float[] embed(String text) {
        return embeddingModel
                .embedForResponse(List.of(text))
                .getResults()
                .get(0)
                .getOutput();
    }
}
