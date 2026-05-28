package com.example.ex4.aspect;

import org.aspectj.lang.*;
import org.aspectj.lang.annotation.*;
import org.slf4j.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    @Before("execution(* com.example.studentapi.controller.*.*(..))")
    public void logBeforeController(JoinPoint joinPoint) {
        logger.info("[AOP @Before] Method: {}, Args: {}",
                joinPoint.getSignature().getName(),
                Arrays.toString(joinPoint.getArgs()));
    }

    @AfterThrowing(
            pointcut = "execution(* com.example.studentapi.service.*.*(..))",
            throwing = "ex"
    )
    public void logAfterThrowingService(JoinPoint joinPoint, Exception ex) {
        logger.warn("[AOP @AfterThrowing] Method: {}, Exception: {}",
                joinPoint.getSignature().getName(),
                ex.getMessage());
    }

    @Around("execution(* com.example.studentapi.controller.*.*(..))")
    public Object logAroundController(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long end = System.currentTimeMillis();

        logger.info("[AOP @Around] Method: {}, Time: {} ms",
                joinPoint.getSignature().getName(),
                end - start);

        return result;
    }
}