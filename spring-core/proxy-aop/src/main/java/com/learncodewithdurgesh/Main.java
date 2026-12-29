package com.learncodewithdurgesh;

import com.learncodewithdurgesh.service.BankService;
import com.learncodewithdurgesh.service.BankServiceImpl;
import com.learncodewithdurgesh.service.dynamicproxy.LogginInvocationHandler;
import com.learncodewithdurgesh.service.proxy.BankServiceProxy;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.lang.reflect.Proxy;

public class Main {
    static void main() {
        System.out.println("hello started:");
//        var targetObject = new BankServiceImpl();
//        var proxyBankService= new BankServiceProxy(targetObject);

        //creating dynamic proxy object

//        BankService proxy = (BankService)
//                Proxy
//                        .newProxyInstance(
//                                BankService.class.getClassLoader(),
//                                new Class<?>[]{
//                                        BankService.class
//                                },
//                                new LogginInvocationHandler(targetObject)
//                        );
//
//        System.out.println(proxy.getClass().getName());
//        System.out.println(targetObject.getClass().getName());

        var context= new AnnotationConfigApplicationContext(AppConfig.class);
        var targetObject =context.getBean(BankService.class);

        targetObject.deposit(5000);
        targetObject.withdraw(1000);
        targetObject.transfer(2000);

        System.out.println("Balance is "+targetObject.getBalance());
    }
}
