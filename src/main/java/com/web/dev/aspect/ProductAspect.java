package com.web.dev.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class ProductAspect {

    @Pointcut("execution(* com.web.dev.service.ProductService.*(..))")
    public void serviceMethods() {}

    @Pointcut("execution(org.springframework.http.ResponseEntity com.web.dev.controller.ProductController.*(..)) || execution(java.util.List com.web.dev.controller.ProductController.*(..))")
    public void controllerResponseMethods() {}

    @Pointcut("execution(* com.web.dev.service.ProductService.create(..))")
    public void createProductMethod() {}

    @Before("serviceMethods()")
    public void logBeforeServiceMethod(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();
        System.out.println("Before: Виклик методу в ProductService: " + methodName + " з аргументами: " + Arrays.toString(args));
    }

    @AfterReturning(pointcut = "controllerResponseMethods()", returning = "result")
    public void logAfterReturningController(JoinPoint joinPoint, Object result) {
        String methodName = joinPoint.getSignature().getName();
        System.out.println("AfterReturning: Метод в ProductController повернув: " + methodName + ", результат: " + result);
    }

    @Around("createProductMethod()")
    public Object logAroundCreate(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();
        System.out.println("Around: Початок створення продукту");

        Object result = joinPoint.proceed();

        long endTime = System.currentTimeMillis();
        System.out.println("Around: Створення продукту завершено за " + (endTime - startTime) + " мс, результат: " + result);
        return result;
    }
}