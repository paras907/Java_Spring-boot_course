package com.learncodewithdurgesh;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class NotificationManager
{


    //collection autowiring
    //private  final List<NotificationService> services;

    //map autowiring
    private  final Map<String,NotificationService> serviceMap;

    public NotificationManager(Map<String, NotificationService> serviceMap) {
        this.serviceMap = serviceMap;
    }

    //    public NotificationManager(List<NotificationService> services) {
//        this.services = services;
//    }

    public void sendNotificationToAllChannel(String type,String message){
        //we need all implementation of NotificationService
//        System.out.println("size of the notification services : "+services.size());
//        services.forEach(service->{
//            System.out.println(service.getClass().getName());
//        });
//        System.out.println("Size of map : "+serviceMap.size());
//        serviceMap.forEach((key,value)->{
//            System.out.println(key+ " : "+value);
//        });

        NotificationService notificationService = serviceMap.get(type);
        if(notificationService==null){
            throw new IllegalArgumentException("This type of notification service not found");
        }

        notificationService.sendNotification("Sending notification using "+type);

    }

}
