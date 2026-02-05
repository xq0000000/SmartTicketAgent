package cn.wang.boot.smart.service;


import cn.wang.boot.smart.dto.AskRequest;

/**
 * 工单 Service
 */
public interface TicketService {

    /**
     * 提交问题
     *
     * @param askRequest 用户问题
     * @return 答案
     */
    String handleQuestion(AskRequest askRequest);
}
