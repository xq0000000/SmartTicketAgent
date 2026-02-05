package cn.wang.boot.smart.infra;

import jakarta.annotation.Resource;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

/**
 * 核心执行者（AOP）
 */
@Aspect
@Component
public class RateLimitAspect {

    @Resource
    private RateLimiterFactory rateLimiterFactory;

    @Around("@annotation(rateLimit)")
    public Object around(ProceedingJoinPoint pjp, RateLimit rateLimit) throws Throwable {
        String key = buildKey(pjp);
        RateLimiter limiter = rateLimiterFactory.getLimiter(key, rateLimit);
        if (!limiter.tryAcquire()) {
            throw new RuntimeException("请求过于频繁，请稍后再试");
        }
        return pjp.proceed();
    }

    private String buildKey(ProceedingJoinPoint pjp) {
        MethodSignature signature = (MethodSignature) pjp.getSignature();
        return signature.getDeclaringTypeName() + "#" + signature.getMethod().getName();
    }
}
