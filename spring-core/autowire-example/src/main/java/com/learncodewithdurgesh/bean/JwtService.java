package com.learncodewithdurgesh.bean;

import com.learncodewithdurgesh.NotificationManager;
import org.springframework.beans.factory.annotation.Autowired;

public class JwtService {
    private final NotificationManager notificationManager;

//    public JwtService() {
//        System.out.println("Jwt created:");
//    }

    public JwtService(NotificationManager notificationManager) {
        this.notificationManager = notificationManager;
        System.out.println("Jwt Created:");
        System.out.println("notification manager injected " + notificationManager);
    }
}
