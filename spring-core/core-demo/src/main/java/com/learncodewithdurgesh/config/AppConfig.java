package com.learncodewithdurgesh.config;

import com.learncodewithdurgesh.emaildemo.EmailSender;
import com.learncodewithdurgesh.emaildemo.EmailService;
import com.learncodewithdurgesh.emaildemo.NotificationSender;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import java.net.http.HttpClient;
import java.time.Duration;

@Configuration
//indicates that this class contains beans configurations
public class AppConfig {

    @Bean(name = "notificationSender")
    //indicates that the objects returned by this method should be managed by the spring container
    public NotificationSender notificationSender(){
        System.out.println("creating beans ");
        return new EmailSender();
    }


    @Bean(name = "emailService")
    public EmailService emailService(
            NotificationSender sender
    ){
        EmailService emailService = new EmailService();
        emailService.setNotificationSender(sender);
        return emailService;
    }

    @Bean
    public HttpClient httpClient(){
        return HttpClient
                .newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();
    }
}
