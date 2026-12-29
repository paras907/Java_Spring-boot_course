package com.learncodewithdurgesh;

import com.learncodewithdurgesh.config.AppConfig;
import com.learncodewithdurgesh.lifecycle.AuthService;
import com.learncodewithdurgesh.service.BankService;
import com.learncodewithdurgesh.ui.BankingConsole;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    void main(String[] args) {
        IO.println("=========*****MAIN****==============");

//        var appContext= new ClassPathXmlApplicationContext("config/app.xml");


        var appContext = new AnnotationConfigApplicationContext(AppConfig.class);
//        appContext.setDisplayName("Lifecycle context");
//        AuthService authService = appContext.getBean(AuthService.class);
//        System.out.println("----Main PRINT-----");
//        System.out.println(authService);
//        System.out.println("Name of the bean is "+authService.getBeanName());

//
//        BankService bankService = appContext.getBean(BankService.class);
//
//        System.out.println(bankService);
//
//        BankService bankService1 = appContext.getBean(BankService.class);
//
//        System.out.println(bankService1);
//
//        BankService bankService2 = appContext.getBean(BankService.class);
//        System.out.println(bankService2);


        BankingConsole bankingConsole = appContext.getBean("bankingConsole", BankingConsole.class);
        bankingConsole.start();

        appContext.registerShutdownHook();

    }
}
