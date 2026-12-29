package com.learncodewithdurgesh;

import com.learncodewithdurgesh.emaildemo.EmailSender;
import com.learncodewithdurgesh.emaildemo.NotificationSender;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.GenericApplicationContext;

public class ProgrammaticMain {
    void main() {


        try (var context = new GenericApplicationContext()) {


            context.registerBean("emailSender", NotificationSender.class, EmailSender::new);
            context.refresh();

            EmailSender emailSender = context.getBean("emailSender", EmailSender.class);
            System.out.println(emailSender);
            emailSender.send("dev@email.com","this is custom work");


        }

    }
}
