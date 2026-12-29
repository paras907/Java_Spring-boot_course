package com.learncodewithdurgesh;

import org.springframework.context.annotation.Fallback;
import org.springframework.context.annotation.Primary;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component("emailService")
//@Primary
@Fallback
@Order(2)
public class EmailNotificationService implements  NotificationService{
    public EmailNotificationService() {
        System.out.println("EmailNotificationService Created");
    }

    @Override
    public void sendNotification(String message) {
        System.out.println("Emailed : "+message);
    }
}
