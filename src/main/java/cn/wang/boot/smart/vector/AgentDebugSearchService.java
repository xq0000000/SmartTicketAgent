package cn.wang.boot.smart.vector;

import cn.wang.boot.smart.entity.AgentDebugVectorDO;
import cn.wang.boot.smart.mapper.AgentDebugVectorMapper;
import cn.wang.boot.smart.utils.BeanUtils;
import cn.wang.boot.smart.vo.AgentDebugSearchVO;
import com.alibaba.fastjson.JSON;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 语义搜索 Service
 */
@Service
public class AgentDebugSearchService {

    @Resource
    private AgentDebugVectorMapper mapper;

    @Resource
    private EmbeddingService embeddingService;

    /**
     * 语义搜索
     *
     * @param query 查询内容
     * @param topK 前k个
     * @return 相似语义列表
     */
    public List<AgentDebugSearchVO> semanticSearch(String query, int topK) {
        float[] queryEmbedding = embeddingService.embed(query);

        List<AgentDebugVectorDO> all = mapper.selectList(null);
        List<AgentDebugSearchVO> agentDebugSearchVOList = BeanUtils.toBean(all, AgentDebugSearchVO.class);
        return agentDebugSearchVOList.stream()
                .map(item -> {
                    // 转化向量格式
                    float[] e = JSON.parseObject(item.getEmbedding(), float[].class);
                    // 计算余弦相似度
                    double score = cosine(queryEmbedding, e);
                    item.setScore(score);
                    return item;
                })
                // 排序余弦相似度
                .sorted((a, b) -> Double.compare(b.getScore(), a.getScore()))
                .limit(topK)
                .toList();
    }

    /**
     * 计算向量余弦相似度 ： 1：方向相同，-1：方向相反，0：无关
     *
     * @param a 向量a
     * @param b 向量b
     * @return 余弦相似度
     */
    private double cosine(float[] a, float[] b) {
        double dot = 0, na = 0, nb = 0;
        // 公式 A*B/|A|*|B|
        // |A|= sqrt(A*A)
        for (int i = 0; i < a.length; i++) {
            dot += a[i] * b[i];
            na += a[i] * a[i];
            nb += b[i] * b[i];
        }
        return dot / (Math.sqrt(na) * Math.sqrt(nb));
    }

}
