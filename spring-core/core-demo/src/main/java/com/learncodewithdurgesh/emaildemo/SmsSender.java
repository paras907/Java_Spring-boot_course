package com.learncodewithdurgesh.emaildemo;

import org.springframework.stereotype.Component;

//@Component
public class SmsSender implements NotificationSender {
    @Override
    public void send(String recipient, String message) {
        System.out.println("SMS: " + recipient + " - " + message);
    }
}
