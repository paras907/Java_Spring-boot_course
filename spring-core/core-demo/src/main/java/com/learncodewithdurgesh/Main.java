package com.learncodewithdurgesh;

import com.learncodewithdurgesh.cardemo.CarTataSafari;
import com.learncodewithdurgesh.cardemo.Engine;
import com.learncodewithdurgesh.emaildemo.EmailSender;
import com.learncodewithdurgesh.emaildemo.EmailService;
import com.learncodewithdurgesh.emaildemo.SmsSender;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    static void main() throws InterruptedException {


        ApplicationContext context = new ClassPathXmlApplicationContext("config.xml");
        System.out.println(context);

        Engine engine1 = context.getBean("engine1", Engine.class);
        System.out.println(engine1);
        engine1.start();
        System.out.println("-------------");

        CarTataSafari safaricar1 = context.getBean("safaricar1", CarTataSafari.class);
        safaricar1.startCar();


//        IO.println("hey welcome to DI project");
//        //going to create car tata safari and then start the car
//        CarTataSafari tataSafari = new CarTataSafari();
//        tataSafari.startCar();
//
//        //This is dependency of EmailService
//        var notificationSender= new EmailSender();
//        EmailService emailService = new EmailService();
//
//        emailService.setNotificationSender(notificationSender);
//
//        emailService.notifyUser("support@learncodewithdurgesh.com", "Your tata safari stated...");


    }
}
