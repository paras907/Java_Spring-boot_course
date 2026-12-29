package com.learncodewithdurgesh.service.dynamicproxy;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class LogginInvocationHandler implements InvocationHandler {
    private final Object target;

    public LogginInvocationHandler(Object target) {
        this.target = target;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {

        System.out.println("Starting method : " + method.getName());
        long startTime = System.nanoTime();

        try {


            //actual method call
            Object result = method.invoke(target, args);

            System.out.println("Method invoked successful");

            return result;


        } catch (InvocationTargetException exception) {

            System.out.println("method called failded");
            throw exception.getCause();
        } finally {

            long duration = System.nanoTime() - startTime;
            System.out.println("Execution Time " + duration / 1_000_000.0 + "ms");
        }


    }
}
