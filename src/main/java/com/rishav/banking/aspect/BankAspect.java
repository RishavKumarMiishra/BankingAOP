package com.rishav.banking.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class BankAspect {

    @Before("execution(* com.rishav.banking.service.*.*(..))")
    public void logExecution(JoinPoint joinPoint) {
        System.out.println("Executing service method: " + joinPoint.getSignature().getName());
    }

    @Before("within(com.rishav.banking.service..*)")
    public void logWithinPackage() {
        System.out.println("Method inside service package invoked");
    }

    @Before("@within(org.springframework.stereotype.Service)")
    public void logServiceAnnotationClasses() {
        System.out.println("Class annotated with @Service executed");
    }

    @Before("target(com.rishav.banking.service.BankService)")
    public void logSpecificTargetObject() {
        System.out.println("Target object is BankService");
    }

    @Before("@annotation(com.rishav.banking.annotation.TrackExecution)")
    public void logTrackedMethods() {
        System.out.println("Tracked method executed");
    }
}
