package com.learncodewithdurgesh;

import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@Configuration
@ComponentScan("com.learncodewithdurgesh")
@EnableAspectJAutoProxy
public class AppConfig
{
}
