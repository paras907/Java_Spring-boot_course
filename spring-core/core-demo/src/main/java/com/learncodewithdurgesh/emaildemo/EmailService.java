package com.learncodewithdurgesh.emaildemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

//@Service("emailService")
public class EmailService {

    private NotificationSender notificationSender;

    //constructor injection
//    public EmailService(NotificationSender notificationSender) {
//        this.notificationSender = notificationSender;
//    }

    //setter injection
//    @Autowired
//    @Qualifier("smsSender")
    public void setNotificationSender(NotificationSender sender) {
        this.notificationSender = sender;
    }
    //field injection
    //directly field values injection


    public void notifyUser(String recipient, String message) {
        notificationSender.send(recipient, message);
    }
}
