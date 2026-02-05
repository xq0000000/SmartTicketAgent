package cn.wang.boot.smart.vector;

import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 相似度查询
 */
@Service
public class SimilaritySearchService {

    private final EmbeddingService embeddingService;

    private final VectorRepository vectorRepository;

    public SimilaritySearchService(EmbeddingService embeddingService, VectorRepository vectorRepository) {
        this.embeddingService = embeddingService;
        this.vectorRepository = vectorRepository;
    }

//    public List<String> searchSimilar(String text) {
//        float[] vector = embeddingService.embed(text);
//        return vectorRepository.search(vector, 5);
//    }
}
