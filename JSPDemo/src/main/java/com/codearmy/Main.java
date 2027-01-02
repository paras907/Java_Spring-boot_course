package com.codearmy;

import com.codearmy.config.WebConfig;
import org.apache.catalina.Context;
import org.apache.catalina.LifecycleException;
import org.apache.catalina.Wrapper;
import org.apache.catalina.startup.Tomcat;
import org.apache.jasper.servlet.JasperInitializer;
import org.apache.jasper.servlet.JspServlet;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;

import java.io.File;
import java.util.Set;

public class Main {
    public static void main(String[] args) throws LifecycleException {
        Tomcat tomcat = new Tomcat();
        tomcat.setPort(8080);
        tomcat.getConnector();

        String contextPath = "";
        String baseDoc = new File("src/main/webapp").getAbsolutePath();

        // CHANGED: use addContext instead of addWebapp for programmatic servlet setup
        Context context = tomcat.addContext(contextPath, baseDoc);

        // Register Jasper for JSP support
        context.addServletContainerInitializer(new JasperInitializer(), Set.of());

        Wrapper jspWrapper = Tomcat.addServlet(context, "jsp", new JspServlet());
        jspWrapper.setLoadOnStartup(3);
        context.addServletMappingDecoded("*.jsp", "jsp");
        context.addServletMappingDecoded("*.jspx", "jsp");

        // Register Spring DispatcherServlet
        AnnotationConfigWebApplicationContext springContext = new AnnotationConfigWebApplicationContext();
        springContext.register(WebConfig.class);

        DispatcherServlet dispatcherServlet = new DispatcherServlet(springContext);
        Wrapper dispatcherWrapper = Tomcat.addServlet(context, "dispatcherServlet", dispatcherServlet);
        dispatcherWrapper.setLoadOnStartup(1); // CHANGED: initialize Spring immediately on startup
        context.addServletMappingDecoded("/", "dispatcherServlet"); // CHANGED: use addServletMappingDecoded

        tomcat.start();
        System.out.println("Tomcat Started on http://localhost:8080/");
        tomcat.getServer().await();
    }
}
