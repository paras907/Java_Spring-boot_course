☕ Java & Spring Boot Full Course — Practice & Projects

A structured collection of hands-on practice code, architectural demos, and mini-projects built while following the Learn Code With Durgesh and Coder Army Spring Boot courses. This repository documents my step-by-step progression from Core Java HTTP networking, Servlets, Spring MVC, and JSP to Spring IoC internals, Maven multi-module setups, AOP, Spring Boot auto-configuration, and RESTful CRUD APIs with MySQL.





📂 Repository Directory Structure

Show Code
Download diagram SVG

🧩 Modules Overview


Module / Folder	Focus Area	Key Concepts & Classes Covered
simple-server-core-java/
	Core Java Networking	Built a raw HTTP/Socket server (MainSever.java) from scratch to understand how request headers, streams, and responses work before using web frameworks.
spring-core/core-demo/
	Spring IoC & DI	Bean instantiation and dependency injection across all three configuration approaches: XML (config.xml), Java Config (@Configuration, @Bean), and Annotations (@Component, @Autowired).
spring-core/autowire-example/
	Bean Wiring & Scope	Resolving ambiguity across multiple implementations (EmailNotificationService, SmsNotificationService), using @Primary, @Qualifier, and TransactionContext.
spring-core/proxy-aop/
	Proxies & Spring AOP	Implementing the Proxy design pattern manually (BankServiceProxy), via Java Reflection (LogginInvocationHandler), and declaratively with Spring AOP (@Aspect, @Before, @After, @Around, Pointcuts).
spring-core/smart-banking-app/
	End-to-End Core Mini-Project	A console-based banking application integrating IoC, bean lifecycles (AuthService, JwtService), repository abstractions (in-memory & file-based), and console UI.
demo-maven-parent-project/
	Multi-Module Maven	Parent-child pom.xml dependency management separating domain models (core-project) from REST controllers (apis-project).
demo-boot/
	Spring Boot Foundations	Spring Boot project bootstrapping, starter dependencies, auto-configuration, and application.properties setup.
spring-boot-1st/
	Properties & Startup Runners	(Lectures 9–10) Externalizing configuration in application.properties, injecting values via @Value (PaymentProperties), and executing startup tasks with CommandLineRunner (DemoRunner) using constructor injection (PaymentGateway).
crudSpringBootDemo/
	REST APIs & Spring Data JPA	(Lectures 11–13) End-to-end CRUD operations with MySQL (Student, StudentRepository, StudentService, StudentController), @GeneratedValue(strategy = GenerationType.IDENTITY), derived query methods for soft deletes (findByIdAndIsDeletedFalse), and Hibernate SQL logging (ddl-auto=update, format_sql=true).
ServletCrudDemo/
	Jakarta Servlets & Tomcat	(Lecture 14) Low-level web request/response lifecycle (HttpServlet, doGet, doPost), web.xml / @WebServlet routing, JDBC/DAO CRUD operations, and WAR packaging deployed on Apache Tomcat.
SpringMVCDemo/
	Spring MVC Architecture	(Lecture 15) Front-controller request flow using DispatcherServlet, HandlerMapping, @Controller, Model / ModelAndView, and InternalResourceViewResolver resolving JSP views.
JSPDemo/
	JavaServer Pages (JSP)	(Lecture 15) Server-side dynamic HTML rendering using JSP scriptlets, expressions, directives, JSTL, and forwarding data from Servlets via RequestDispatcher.


🛠️ Tech Stack

• Language: Java 17+ (Core, JDBC & Reflection API)
• Web & Frameworks: Jakarta Servlets, Spring MVC, JSP, Spring Framework (Core, Context, AOP) & Spring Boot 3.x, Spring Data JPA
• Server & Database: Apache Tomcat & MySQL 8.0
• Build & Dependency Management: Apache Maven (Single, Multi-Module, JAR & WAR packaging)
• Version Control: Git & GitHub

🚀 Getting Started


Prerequisites

• JDK 17 or higher installed
• Apache Maven (or use the included ./mvnw wrapper)
• Apache Tomcat 10+ (required for WAR-based modules: ServletCrudDemo, SpringMVCDemo, JSPDemo)
• MySQL Server 8.0+ (required for crudSpringBootDemo and ServletCrudDemo)
• IDE & API Client: IntelliJ IDEA (or VS Code / Eclipse) and Postman

Setup & Execution

1. Clone the repository:bash
git clone https://github.com
cd Java_Spring-boot_course
Use code with caution.
2. Database Setup (for crudSpringBootDemo & ServletCrudDemo):
Create a database in MySQL (CREATE DATABASE student_crud_db;) and update application.properties (or your JDBC config) with your local credentials:properties
spring.datasource.url=jdbc:mysql://localhost:3306/student_crud_db
spring.datasource.username=root
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
Use code with caution.
3. Navigate into any module folder:bash
cd spring-boot-1st
Use code with caution.
4. Run the module:
	• For Spring Core / Console modules (core-demo, proxy-aop, smart-banking-app):
Open the folder in your IDE and run the class containing public static void main(String[] args).
	• For Spring Boot modules (demo-boot, spring-boot-1st, crudSpringBootDemo):bash
./mvnw spring-boot:run
Use code with caution.
(On Windows Command Prompt/PowerShell, use mvnw.cmd spring-boot:run)
	• For Traditional Web / WAR modules (ServletCrudDemo, SpringMVCDemo, JSPDemo):
Package with ./mvnw clean package and deploy the generated .war file to your Apache Tomcat webapps/ directory (or run directly via your IDE's Tomcat server configuration).

👤 Author

Paras — @paras907 on GitHub
