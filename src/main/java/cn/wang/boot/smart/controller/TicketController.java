package cn.wang.boot.smart.controller;

import cn.wang.boot.smart.dto.AfterSalesTriageRequest;
import cn.wang.boot.smart.dto.AfterSalesTriageResponse;
import cn.wang.boot.smart.dto.AskRequest;
import cn.wang.boot.smart.service.AfterSalesTriageService;
import cn.wang.boot.smart.service.TicketService;
import cn.wang.boot.smart.vector.AgentDebugSearchService;
import cn.wang.boot.smart.vo.AgentDebugSearchVO;
import jakarta.annotation.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/ticket")
@Validated
public class TicketController {

    @Resource
    private TicketService ticketService;

    @Resource
    private AgentDebugSearchService agentDebugSearchService;

    @Resource
    private AfterSalesTriageService afterSalesTriageService;

    /**
     * 提问问题
     *
     * @param askRequest 问题
     * @return 答案
     */
    @PostMapping("/ask")
    public ResponseEntity<Map<String, Object>> ask(@RequestBody AskRequest askRequest) {

        String answer = ticketService.handleQuestion(askRequest);

        Map<String, Object> res = new HashMap<>();
        res.put("answer", answer);

        return ResponseEntity.ok(res);
    }


    /**
     * 电商售后工单分流（场景/优先级/是否转人工）
     *
     * @param request 分流请求
     * @return 分流结果
     */
    @PostMapping("/aftersales/triage")
    public ResponseEntity<AfterSalesTriageResponse> triageAfterSales(@RequestBody @jakarta.validation.Valid AfterSalesTriageRequest request) {
        AfterSalesTriageResponse result = afterSalesTriageService.triage(request.getQuestion());
        return ResponseEntity.ok(result);
    }

    /**
     * 语义搜索
     *
     * @param query 查找内容
     * @return 结果
     */
    @GetMapping("/agent/debug/semantic-search")
    public List<AgentDebugSearchVO> search(@RequestParam String query) {
        return agentDebugSearchService.semanticSearch(query, 5);
    }

    /**
     * 测试压测
     *
     * @return 测试压测
     */
    @GetMapping("/hello")
    public ResponseEntity<String> hello() {

        String hello = "Hello World!";

        return ResponseEntity.ok(hello);
    }

}
