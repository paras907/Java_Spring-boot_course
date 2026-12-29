package com.learncodewithdurgesh;

import org.springframework.context.annotation.Primary;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component("sms")
@Primary
@Order(1)
public class SmsNotificationService implements  NotificationService{
    @Override
    public void sendNotification(String message) {
        System.out.println("Send sms "+message);
    }
}
