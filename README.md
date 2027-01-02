# ☕ Java & Spring Boot Full Course — Practice & Projects

A structured collection of hands-on practice code, architectural demos, and mini-projects built while following the **Learn Code With Durgesh** and **Coder Army** Spring Boot courses. This repository documents my step-by-step progression from Core Java HTTP networking and Spring IoC internals to Maven multi-module setups, Proxies, Aspect-Oriented Programming (AOP), and Spring Boot configuration & startup runners.

![Java](/badge/Java-17-orange?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](/badge/Spring_Boot-3.x-brightgreen?style=for-the-badge&logo=springboot&logoColor=white)
![MySQL](/badge/MySQL-8.0-blue?style=for-the-badge&logo=mysql&logoColor=white)
![Maven](/badge/Apache_Maven-red?style=for-the-badge&logo=apachemaven&logoColor=white)
![Status](/badge/Status-Active-blueviolet?style=for-the-badge)

---

## 📂 Repository Directory Structure

# Java & Spring Boot Backend Engineering

A structured hands-on repository covering Java backend fundamentals—from low-level HTTP servers and Spring Core internals to multi-module Maven builds, Spring Boot auto-configuration, and RESTful CRUD APIs with MySQL.

## 📂 Repository Structure

```text
Java_Spring-boot_course/
├── simple-server-core-java/        # Core Java low-level HTTP server (without frameworks)
├── spring-core/
│   ├── core-demo/                  # IoC Container & DI (XML, Java Config, Annotations)
│   ├── autowire-example/           # Bean wiring, @Primary, @Qualifier & context handling
│   ├── proxy-aop/                  # Static Proxy, JDK Dynamic Proxy & Spring AOP (@Aspect)
│   └── smart-banking-app/          # Console banking mini-project combining Spring Core concepts
├── demo-maven-parent-project/      # Multi-module Maven architecture (parent, core, apis)
├── demo-boot/                      # Spring Boot foundational setup & starter practice
├── spring-boot-1st/                # Spring Boot Core, Auto-Configuration, @Value & Runners (Lectures 9–10)
└── crudSpringBootDemo/             # REST API & Spring Data JPA CRUD with MySQL & soft delete (Lectures 11–13)
```

---

## 🧩 Modules Overview

| Module / Folder | Focus Area | Key Concepts & Classes Covered |
| :--- | :--- | :--- |
| **`simple-server-core-java/`** | Core Java Networking | Built a raw HTTP/Socket server (`MainSever.java`) from scratch to understand how request headers, streams, and responses work before using web frameworks. |
| **`spring-core/core-demo/`** | Spring IoC & DI | Bean instantiation and dependency injection across all three configuration approaches: XML (`config.xml`), Java Config (`@Configuration`, `@Bean`), and Annotations (`@Component`, `@Autowired`). |
| **`spring-core/autowire-example/`** | Bean Wiring & Scope | Resolving ambiguity across multiple implementations (`EmailNotificationService`, `SmsNotificationService`), using `@Primary`, `@Qualifier`, and `TransactionContext`. |
| **`spring-core/proxy-aop/`** | Proxies & Spring AOP | Implementing the Proxy design pattern manually (`BankServiceProxy`), via Java Reflection (`LogginInvocationHandler`), and declaratively with Spring AOP (`@Aspect`, `@Before`, `@After`, `@Around`, Pointcuts). |
| **`spring-core/smart-banking-app/`** | End-to-End Core Mini-Project | A console-based banking application integrating IoC, bean lifecycles (`AuthService`, `JwtService`), repository abstractions (in-memory & file-based), and console UI. |
| **`demo-maven-parent-project/`** | Multi-Module Maven | Parent-child `pom.xml` dependency management separating domain models (`core-project`) from REST controllers (`apis-project`). |
| **`demo-boot/`** | Spring Boot Foundations | Spring Boot project bootstrapping, starter dependencies, auto-configuration, and `application.properties` setup. |
| **`spring-boot-1st/`** | Properties & Startup Runners | *(Coder Army Lectures 9 & 10)* Externalizing configuration in `application.properties`, injecting values via `@Value` (`PaymentProperties`), and executing startup tasks with `CommandLineRunner` (`DemoRunner`) using constructor injection (`PaymentGateway`). |
| **`crudSpringBootDemo/`** | REST APIs & Spring Data JPA | End-to-end CRUD operations with MySQL (`Student`, `StudentRepository`, `StudentService`, `StudentController`), `@GeneratedValue(strategy = GenerationType.IDENTITY)`, derived query methods for soft deletes (`findByIdAndIsDeletedFalse`), and Hibernate SQL logging (`ddl-auto=update`, `format_sql=true`). |

---

## 🛠️ Tech Stack

* **Language:** Java (Core & Reflection API)
* **Frameworks:** Spring Framework (Core, Context, AOP) & Spring Boot
* **Build & Dependency Management:** Apache Maven (Single & Multi-Module)
* **Version Control:** Git & GitHub

---

## 🚀 Getting Started

### Prerequisites
* **JDK 17** or higher installed
* **Apache Maven** (or use the included `./mvnw` wrapper)
* **MySQL Server 8.0+** (required for crudSpringBootDemo)
* **IDE & API Client:** IntelliJ IDEA (or VS Code / Eclipse) and Postman

### Setup & Execution

1. **Clone the repository:**
   ```bash
   git clone https://github.com
   cd Java_Spring-boot_course
   ```

2. **Database Setup (for `crudSpringBootDemo` only):**
   Create a database in MySQL (e.g., `CREATE DATABASE student_crud_db;`) and update
   `crudSpringBootDemo/src/main/resources/application.properties` with your local credentials:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/student_crud_db
   spring.datasource.username=root
   spring.datasource.password=your_password
   spring.jpa.hibernate.ddl-auto=update
   ```

4. **Navigate into any module folder:**
   ```bash
   cd spring-boot-1st
   ```

5. **Run the module:**
   * **For Spring Core / Console modules (`core-demo`, `proxy-aop`, `smart-banking-app`):**
     Open the folder in your IDE and run the class containing `public static void main(String[] args)`.
   * **For Spring Boot modules (`demo-boot`, `spring-boot-1st`):**
     ```bash
     ./mvnw spring-boot:run
     ```
     *(On Windows Command Prompt/PowerShell, use `mvnw.cmd spring-boot:run`)*

---

## 👤 Author

**Paras** — [@paras907](https://github.com) on GitHub
