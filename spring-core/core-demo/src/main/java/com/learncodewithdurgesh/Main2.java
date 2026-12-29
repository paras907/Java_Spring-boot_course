package com.learncodewithdurgesh;

import com.learncodewithdurgesh.emaildemo.EmailService;
import org.springframework.beans.factory.support.DefaultListableBeanFactory;
import org.springframework.beans.factory.xml.XmlBeanDefinitionReader;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main2 {
    void main() {



//        var factory= new DefaultListableBeanFactory();
//        var reader= new XmlBeanDefinitionReader(factory);
//        reader.loadBeanDefinitions("classpath:config.xml");



        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("config.xml");
        var emailService = applicationContext.getBean("emailService", EmailService.class);
        emailService.notifyUser("dev@substringtechnologies.com", "Hey this email is send from web app");


    }
}
