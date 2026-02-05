package cn.wang.boot.smart.service;

import cn.wang.boot.smart.dto.AskRequest;
import cn.wang.boot.smart.entity.TicketDO;
import cn.wang.boot.smart.mapper.TicketMapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import jakarta.annotation.Resource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

/**
 * 工单 Service 实现类
 */
@Service
public class TicketServiceImpl implements TicketService{

    private static final Logger logger = LoggerFactory.getLogger(TicketServiceImpl.class); // 日志记录器

    @Resource
    private TicketMapper ticketMapper;

    @Resource
    private ChatClient dashScopeChatClient;

    @Resource
    private RedisTemplate redisTemplate;

    /**
     * 提交问题
     *
     * @param askRequest 用户问题
     * @return 答案
     */
    @Override
    public String handleQuestion(AskRequest askRequest) {
        // 1. 从redis里获取缓存答案
        Object cachedAnswer = redisTemplate.opsForValue().get(askRequest.getQuestion());
        if (cachedAnswer != null) {
            logger.info("Redis缓存命中，问题：{}，答案：{}", askRequest.getQuestion(), cachedAnswer);
            return cachedAnswer.toString();
        }

        // 2. redis里没有，从数据库里面查询
        QueryWrapper<TicketDO> wrapper = new QueryWrapper<>();
        wrapper.eq("question", askRequest.getQuestion()).select("answer");
        TicketDO ticket = ticketMapper.selectOne(wrapper);
        if (ticket != null) {
            return ticket.getAnswer();
        }
        // 3. 数据库里面也没有，调用ChatClient获取答案
        // 流式打印 stream()
        String answer = dashScopeChatClient
                .prompt(askRequest.getQuestion())
                .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, askRequest.getClientId()))
                .call()
                .content();
        TicketDO ticketDO = new TicketDO();
        ticketDO.setQuestion(askRequest.getQuestion());
        ticketDO.setAnswer(answer);
        ticketMapper.insert(ticketDO);

        // 4. 将获取到的答案缓存到redis，如果不设置默认过期时间，默认永不过期
        redisTemplate.opsForValue().set(askRequest.getQuestion(), answer, 1, TimeUnit.HOURS); // 缓存一小时
        logger.info("将问题：{} 和答案：{} 缓存到 Redis，缓存时间：1小时", askRequest.getQuestion(), answer);

        return answer;
    }


    /**
     * 回答失败
     *
     * @param question 问题
     * @param t 异常
     * @return 返回结果
     */
    public String fallbackAnswer(String question, Throwable t) {
        return "抱歉，当前服务繁忙，请稍后再试。";
    }

    /**
     * 保存数据到数据库中
     *
     * @param question 问题
     * @param answer 答案
     * @return 结果
     */
    @Async
    public CompletableFuture<Void> saveAsync(String question, String answer) {
        TicketDO ticketDO = new TicketDO();
        ticketDO.setQuestion(question);
        ticketDO.setAnswer(answer);
        ticketMapper.insert(ticketDO);
        return CompletableFuture.completedFuture(null);
    }
}
