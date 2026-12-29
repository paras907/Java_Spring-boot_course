package com.learncodewithdurgesh.lifecycle;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

@Component("pintoAuthService")
public class AuthService implements BeanNameAware, ApplicationContextAware, BeanPostProcessor, InitializingBean , DisposableBean {
    private JwtService jwtService;
    private String beanName;
    private ApplicationContext context;
    private String developerName;

    @Autowired
    public void setJwtService(JwtService jwtService) {
        System.out.println("calling setter for injection");
        this.jwtService = jwtService;
    }

    public AuthService() {
        System.out.println("Creating bean using default constructor");
    }

    public String getBeanName() {
        return beanName;
    }

    @Override
    public void setBeanName(String name) {
        System.out.println("Bean name is : " + name);
        this.beanName = name;
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
//        this.context = applicationContext;
//        System.out.println("Printing context information");
//        System.out.println(applicationContext.getApplicationName());
//        System.out.println("Hey" + applicationContext.getDisplayName());
    }

//
//    @Override
//    public @Nullable Object postProcessBeforeInitialization(Object bean, String beanName) throws BeansException {
//
//        System.out.println(bean.getClass().getName());
//        if (this.developerName == null)
//            System.out.println("Developer name is not initialized");
//        else
//            System.out.println("Developer name is " + this.developerName);
//
//
//        return bean;
//
//    }

    @PostConstruct
    public void initialize(){

        System.out.println("@PostConstruct");
        System.out.println("initializing developer name");
        this.developerName="Ankit Dev";
    }


    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("afterPropertiesSet");

    }


    public void customInit(){
        System.out.println("Custom Init");
    }

    @PreDestroy
    public void destroyBean(){
        System.out.println("cleanup");
    }

    @Override
    public void destroy() throws Exception {
        System.out.println("Disposable cleanup");
    }
}
