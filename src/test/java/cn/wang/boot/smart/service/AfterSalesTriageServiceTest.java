package cn.wang.boot.smart.service;

import cn.wang.boot.smart.dto.AfterSalesTriageResponse;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class AfterSalesTriageServiceTest {

    private final AfterSalesTriageService service = new AfterSalesTriageService();

    @Test
    void shouldClassifyLogisticsIssue() {
        AfterSalesTriageResponse response = service.triage("我的快递延迟了两天还没到，帮我查下物流");

        Assertions.assertEquals("LOGISTICS_EXCEPTION", response.getScene());
        Assertions.assertEquals("MEDIUM", response.getPriority());
        Assertions.assertFalse(response.isHandoffSuggested());
    }

    @Test
    void shouldClassifyRefundIssue() {
        AfterSalesTriageResponse response = service.triage("我要申请退款，订单已经取消了");

        Assertions.assertEquals("REFUND_RETURN", response.getScene());
        Assertions.assertEquals("MEDIUM", response.getPriority());
        Assertions.assertFalse(response.isHandoffSuggested());
    }

    @Test
    void shouldEscalateComplaintIssue() {
        AfterSalesTriageResponse response = service.triage("商品破损还假货，我要投诉并维权");

        Assertions.assertEquals("PRODUCT_COMPLAINT", response.getScene());
        Assertions.assertEquals("HIGH", response.getPriority());
        Assertions.assertTrue(response.isHandoffSuggested());
    }
}
