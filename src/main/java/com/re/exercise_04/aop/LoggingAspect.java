package com.re.exercise_04.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    @Pointcut("within(com.re.exercise_04.controller..*)")
    public void controllerPointcut() {}

    @Pointcut("within(com.re.exercise_04.service..*)")
    public void servicePointcut() {}

    @Before("controllerPointcut()")
    public void logBeforeController(JoinPoint joinPoint) {
        logger.info("AOP @Before: Entering method: {} with args: {}", 
            joinPoint.getSignature().toShortString(), 
            Arrays.toString(joinPoint.getArgs()));
    }

    @AfterThrowing(pointcut = "servicePointcut()", throwing = "exception")
    public void logAfterThrowingService(JoinPoint joinPoint, Throwable exception) {
        logger.warn("AOP @AfterThrowing: Method {} threw exception: {}", 
            joinPoint.getSignature().toShortString(), 
            exception.getMessage());
    }

    @Around("controllerPointcut()")
    public Object logAroundController(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long executionTime = System.currentTimeMillis() - start;
        logger.info("AOP @Around: Method {} executed in {} ms", 
            joinPoint.getSignature().toShortString(), 
            executionTime);
        return result;
    }
}
