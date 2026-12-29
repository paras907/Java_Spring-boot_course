package com.learncodewithdurgesh;

import com.learncodewithdurgesh.config.AppConfig;
import com.learncodewithdurgesh.emaildemo.EmailService;
import com.learncodewithdurgesh.emaildemo.NotificationSender;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.net.http.HttpClient;

public class JavaConfigMain {
    static void main() {

        System.out.println("Javabased configurations");

        var applicationContext = new AnnotationConfigApplicationContext(AppConfig.class);
        NotificationSender bean = applicationContext.getBean(NotificationSender.class);
        System.out.println(bean);
        EmailService emailServiceBean = applicationContext.getBean("emailService",EmailService.class);
        emailServiceBean.notifyUser("dev@learncodewithdurgesh.com","This is java based sender");

        var httpClient=applicationContext.getBean("httpClient", HttpClient.class);
        System.out.println(httpClient);


    }


}
