# ☕ Java & Spring Boot Full Course — Practice & Projects

A structured collection of hands-on practice code, architectural demos, and mini-projects built while following the **Learn Code With Durgesh** Spring Boot course. This repository documents my step-by-step progression from Core Java HTTP networking and Spring IoC internals to Maven multi-module setups, Proxies, Aspect-Oriented Programming (AOP), and Spring Boot.


• ![Java]( + https:// + img.shields.io/badge/Java-17%2B-orange?style=for-the-badge&logo=openjdk&logoColor=white)
• ![Spring Boot]( + https:// + img.shields.io/badge/Spring%20Boot-3.x-brightgreen?style=for-the-badge&logo=springboot&logoColor=white)
• ![Maven]( + https:// + img.shields.io/badge/Maven-Build%20Tool-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
• ![Status]( + https:// + img.shields.io/badge/Status-Active%20Learning-blue?style=for-the-badge)


---

## 📂 Repository Directory Structure

```text
Java_Spring-boot_course/
├── simple-server-core-java/        # Core Java low-level HTTP server (without frameworks)
├── spring-core/
│   ├── core-demo/                  # IoC Container & DI (XML, Java Config, Annotations)
│   ├── autowire-example/           # Bean wiring, @Primary, @Qualifier & context handling
│   ├── proxy-aop/                  # Static Proxy, JDK Dynamic Proxy & Spring AOP (@Aspect)
│   └── smart-banking-app/          # Console banking mini-project combining Spring Core concepts
├── demo-maven-parent-project/      # Multi-module Maven architecture (parent, core, apis)
├── demo-project/                   # Spring Boot starter & auto-configuration practice
└── demo-boot/                      # Spring Boot foundational setup & properties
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
| **`demo-project/` & `demo-boot/`** | Spring Boot Foundations | Spring Boot project bootstrapping, starter dependencies, auto-configuration, and `application.properties` setup. |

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
* **IDE:** IntelliJ IDEA, Eclipse, or VS Code

### Setup & Execution

1. **Clone the repository:**
   ```bash
   git clone https://github.com
   cd Java_Spring-boot_course
   ```

2. **Navigate into any module folder:**
   ```bash
   cd spring-core/proxy-aop
   ```

3. **Run the module:**
   * **For Spring Core / Console modules (`core-demo`, `proxy-aop`, `smart-banking-app`):**
     Open the folder in your IDE and run the class containing `public static void main(String[] args)`.
   * **For Spring Boot modules (`demo-boot`, `demo-project`):**
     ```bash
     ./mvnw spring-boot:run
     ```
     *(On Windows Command Prompt/PowerShell, use `mvnw.cmd spring-boot:run`)*

---

## 👤 Author

**Paras** — `paras907` on GitHub
