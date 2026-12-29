package com.learncodewithdurgesh;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    static void main() {
        IO.println("Lets start autowiring");
        var context = new AnnotationConfigApplicationContext(AppConfig.class);
        var bankService = context.getBean(BankService.class);
        bankService.transferMoney(200);
        System.out.println("+++++++++++");
        bankService.transferMoney(400);

        /*

        new BankService(
                new AccountRepository(),
                 new EmailNotificationService()
);
         */
    }
}
