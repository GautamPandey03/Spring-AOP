package com.prectice.aop.aopConfig;

import lombok.extern.apachecommons.CommonsLog;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;


@Component
@Aspect
public class LoggingAspect {
    private static final Logger logger  = LoggerFactory.getLogger(LoggingAspect.class);

    @Before("execution(* com.prectice.aop.service.ProductServiceImplemetation.*(..))")
    public void methodCalled(JoinPoint jp){
        logger.info("Method called!!"+jp.getSignature().getName());
    }
    @After("execution(* com.prectice.aop.service.ProductServiceImplemetation.*(..))")
    public void afterCalled(JoinPoint jp){
        logger.info("After method execution: "+jp.getSignature().getName());
    }

    @AfterThrowing("execution(* com.prectice.aop.service.ProductServiceImplemetation.*(..))")
    public void afterThrowError(JoinPoint jp){
        logger.info("After method execution error occurred: "+jp.getSignature().getName());
    }
}
