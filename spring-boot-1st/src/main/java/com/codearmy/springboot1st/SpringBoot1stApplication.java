package com.codearmy.springboot1st;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringBoot1stApplication {

    public static void main(String[] args) {


        SpringApplication.run(SpringBoot1stApplication.class, args);

        ApplicationContext context = SpringApplication.run(SpringBoot1stApplication.class);

//        var paymentGateway = context.getBean(PaymentGateway.class);

//        paymentGateway.getAge();
//        System.out.println(paymentGateway.getAge());'

//        paymentGateway.print();




    }


}
