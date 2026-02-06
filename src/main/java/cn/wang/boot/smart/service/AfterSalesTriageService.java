package cn.wang.boot.smart.service;

import cn.wang.boot.smart.dto.AfterSalesTriageResponse;
import cn.wang.boot.smart.enums.AfterSalesSceneEnum;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 * 电商售后分流服务（MVP: 规则优先）
 */
@Service
public class AfterSalesTriageService {

    private static final List<String> LOGISTICS_KEYWORDS = List.of("物流", "快递", "揽收", "延迟", "未到", "丢件", "配送");
    private static final List<String> REFUND_KEYWORDS = List.of("退款", "退货", "换货", "售后", "退差价", "取消订单");
    private static final List<String> COMPLAINT_KEYWORDS = List.of("破损", "质量", "错发", "漏发", "投诉", "假货", "生气", "差评");
    private static final List<String> HIGH_RISK_KEYWORDS = List.of("投诉", "假货", "生气", "差评", "12315", "维权", "曝光", "紧急");

    public AfterSalesTriageResponse triage(String question) {
        String normalized = normalize(question);

        Set<String> logisticsHits = hitKeywords(normalized, LOGISTICS_KEYWORDS);
        Set<String> refundHits = hitKeywords(normalized, REFUND_KEYWORDS);
        Set<String> complaintHits = hitKeywords(normalized, COMPLAINT_KEYWORDS);

        AfterSalesSceneEnum scene = resolveScene(logisticsHits.size(), refundHits.size(), complaintHits.size());
        String priority = resolvePriority(scene, normalized);
        boolean handoffSuggested = shouldHandoff(scene, priority);

        Set<String> allHits = new LinkedHashSet<>();
        allHits.addAll(logisticsHits);
        allHits.addAll(refundHits);
        allHits.addAll(complaintHits);

        return AfterSalesTriageResponse.builder()
                .scene(scene.code())
                .priority(priority)
                .handoffSuggested(handoffSuggested)
                .matchedKeywords(new ArrayList<>(allHits))
                .build();
    }

    private AfterSalesSceneEnum resolveScene(int logisticsHits, int refundHits, int complaintHits) {
        if (complaintHits >= refundHits && complaintHits >= logisticsHits && complaintHits > 0) {
            return AfterSalesSceneEnum.PRODUCT_COMPLAINT;
        }
        if (refundHits >= logisticsHits && refundHits > 0) {
            return AfterSalesSceneEnum.REFUND_RETURN;
        }
        if (logisticsHits > 0) {
            return AfterSalesSceneEnum.LOGISTICS_EXCEPTION;
        }
        return AfterSalesSceneEnum.GENERAL;
    }

    private String resolvePriority(AfterSalesSceneEnum scene, String normalizedQuestion) {
        if (scene == AfterSalesSceneEnum.PRODUCT_COMPLAINT || containsAny(normalizedQuestion, HIGH_RISK_KEYWORDS)) {
            return "HIGH";
        }
        if (scene == AfterSalesSceneEnum.REFUND_RETURN || scene == AfterSalesSceneEnum.LOGISTICS_EXCEPTION) {
            return "MEDIUM";
        }
        return "LOW";
    }

    private boolean shouldHandoff(AfterSalesSceneEnum scene, String priority) {
        return "HIGH".equals(priority) || scene == AfterSalesSceneEnum.PRODUCT_COMPLAINT;
    }

    private Set<String> hitKeywords(String question, List<String> keywords) {
        Set<String> hits = new LinkedHashSet<>();
        for (String keyword : keywords) {
            if (question.contains(keyword.toLowerCase(Locale.ROOT))) {
                hits.add(keyword);
            }
        }
        return hits;
    }

    private boolean containsAny(String question, List<String> keywords) {
        return !hitKeywords(question, keywords).isEmpty();
    }

    private String normalize(String question) {
        return question == null ? "" : question.toLowerCase(Locale.ROOT).trim();
    }
}
