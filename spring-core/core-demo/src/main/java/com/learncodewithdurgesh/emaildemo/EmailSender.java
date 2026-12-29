package com.learncodewithdurgesh.emaildemo;

import org.springframework.stereotype.Component;

//@Component
public class EmailSender implements  NotificationSender {

    @Override
    public void send(String recipient, String message) {
        //actual email send logic
        System.out.println("Sending EMAIL to: " + recipient);
        System.out.println("Message: " + message);
    }


}
