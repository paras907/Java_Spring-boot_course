package com.learncodewithdurgesh;

import com.learncodewithdurgesh.config.MyConfig;
import com.learncodewithdurgesh.emaildemo.EmailService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class AnnotationMain {
    void main(){
        var applicationContext= new AnnotationConfigApplicationContext(MyConfig.class);
        var emailService = applicationContext.getBean("emailService", EmailService.class);
        emailService.notifyUser("dev@substring.com","This is annotation based config message");

    }
}
