package com.learncodewithdurgesh;

import com.learncodewithdurgesh.bean.JwtService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("com.learncodewithdurgesh")
public class AppConfig {
//    manually: @Bean
//    method --> annotate with @Bean
    @Bean
    public JwtService jwtService(NotificationManager notificationManager){
        return new JwtService(notificationManager);
    }
}
