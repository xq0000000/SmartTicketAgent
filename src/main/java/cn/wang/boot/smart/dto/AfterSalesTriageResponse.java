package cn.wang.boot.smart.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * 电商售后分流结果
 */
@Data
@Builder
public class AfterSalesTriageResponse {

    /**
     * 业务场景
     */
    private String scene;

    /**
     * 紧急程度：LOW / MEDIUM / HIGH
     */
    private String priority;

    /**
     * 是否建议升级人工处理
     */
    private boolean handoffSuggested;

    /**
     * 命中的关键词，用于解释分类原因
     */
    private List<String> matchedKeywords;
}
