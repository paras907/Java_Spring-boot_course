package com.learncodewithdurgesh.aop;


import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
public class LoggingAspect {

    @Pointcut(
            "execution(* com.learncodewithdurgesh.service..*.deposit(..))"
    )
    public void getterDeposit(){

    }

    //cross cutting concerns
    @Before("getterDeposit()")
    public void logBefore(JoinPoint joinPoint) throws Exception {
        System.out.println("Before method: ++++ " + joinPoint.getSignature().getName());
//        if(2<5){
//            throw new Exception("This is forceful execeptoin geneation");
//        }

//        boolean allowed = false;
//        if (!allowed) {
//            throw new SecurityException("Access Denied");
//        }

    }


    @Before("getterDeposit()")
    public void logTime(){
        System.out.println("Method call time is "+ LocalDateTime.now().toLocalTime());
    }


    //    @After("execution(*)")
    @After("execution(* com.learncodewithdurgesh.service..*.transfer(..))")
    public void logAfter(JoinPoint joinPoint) {
        System.out.println("After method");
        System.out.println("Method name is " + joinPoint.getSignature().getName());
    }


    @Before("bean(bankServiceImpl)")
    public void logBankService() {
        System.out.println("Bank service called : @Before advice");
    }

    @AfterThrowing(
            pointcut = "execution(* com.learncodewithdurgesh.service..*.getBalance(..))",
            throwing = "exception",
            argNames = "exception"
    )
    public void afterSuccess(Exception exception) {

//        System.out.println("Balance fetch success");
//        System.out.println("Result "+result);
        System.out.println("Operation failded " + exception.getClass().getSimpleName());

    }

    @Around(
            "execution(* com.learncodewithdurgesh.service..*.getBalance(..))"
    )
    public Object monitor(ProceedingJoinPoint joinPoint) throws Throwable {


        System.out.println("Before method call " + joinPoint.getSignature().getName());

        try {

            Object proceed = joinPoint.proceed();

            System.out.println("After method call " + joinPoint.getSignature().getName());

            return proceed;

        } catch (Throwable ex) {
            System.out.println(ex.getMessage());
            throw ex;
        }
        finally {
            System.out.println("Method completed : finally block");
        }


    }

}
