package com.lb.api.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

/**
 * @Title: ServiceLogAspect
 * @Author Wood
 * @Package com.lb.api.aspect
 * @Date 2025/8/25 19:08
 * @description:
 */
@Component
@Slf4j
@Aspect
public class ServiceLogAspect {
    @Around("execution(* com.lb.service.impl..*.*(..))")
    public Object recordTimeLog(ProceedingJoinPoint joinPoint) throws Throwable {
        long begin = System.currentTimeMillis();

        Object proceed = joinPoint.proceed();
        String pointName = joinPoint.getTarget().getClass().getName()
                            + "."
                            + joinPoint.getSignature().getName();

        long end = System.currentTimeMillis();
        long takeTimes = end - begin;

        if (takeTimes > 3000) {
            log.error("执行位置{}，执行时间太长了，耗费了{}毫秒", pointName, takeTimes);
        } else if (takeTimes > 2000) {
            log.warn("执行位置{}，执行时间稍微有点长，耗费了{}毫秒", pointName, takeTimes);
        } else {
            log.info("执行位置{}，执行时间正常，耗费了{}毫秒", pointName, takeTimes);
        }

        return proceed;
    }
}
