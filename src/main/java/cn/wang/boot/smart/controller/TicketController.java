package cn.wang.boot.smart.controller;

import cn.wang.boot.smart.dto.AskRequest;
import cn.wang.boot.smart.entity.AgentDebugVectorDO;
import cn.wang.boot.smart.service.TicketService;
import cn.wang.boot.smart.vector.AgentDebugSearchService;
import cn.wang.boot.smart.vo.AgentDebugSearchVO;
import jakarta.annotation.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/ticket")
public class TicketController {

    @Resource
    private TicketService ticketService;

    @Resource
    private AgentDebugSearchService agentDebugSearchService;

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
