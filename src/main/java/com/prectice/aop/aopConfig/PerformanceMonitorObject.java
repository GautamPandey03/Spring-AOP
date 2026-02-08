package com.prectice.aop.aopConfig;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class PerformanceMonitorObject {

    private static final Logger logger  = LoggerFactory.getLogger(PerformanceMonitorObject.class);

    @Around("execution(* com.prectice.aop.service.ProductServiceImplemetation.getAllProducts(..))")
    public Object monitorTime(ProceedingJoinPoint jp) throws Throwable {
        long start = System.currentTimeMillis();

        Object proceed = jp.proceed();
        long end= System.currentTimeMillis();
        logger.info("Time taken:  "+(end-start)+"ms");
    return proceed;
    }
}
