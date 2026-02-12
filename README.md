# SpringCoreDemo

This project demonstrates core Spring Framework concepts using XML-based configuration.

## Concepts Covered

- IoC (Inversion of Control)
- Dependency Injection (Setter Injection)
- BeanFactory (Lazy Loading)
- ApplicationContext (Eager Loading)

---

## BeanFactory

BeanFactory is the basic IoC container in Spring.

- Uses Lazy Loading
- Beans are created only when getBean() is called
- Suitable for small-scale applications

Real-Time Example:
BeanFactory is like a tea shop. Tea is prepared only after placing the order.

---

## ApplicationContext

ApplicationContext is the advanced version of BeanFactory.

- Uses Eager Loading
- Beans are created at container startup
- Provides additional enterprise features

Real-Time Example:
ApplicationContext is like a hotel. Food items are already prepared and ready.

---

## Project Structure

SpringCoreDemo  
│  
├── pom.xml  
└── src  
    └── main  
        ├── java  
        │   └── com.nimblix  
        │        ├── Engine.java  
        │        ├── Car.java  
        │        ├── BeanFactoryApp.java  
        │        └── ApplicationContextApp.java  
        └── resources  
             └── beans.xml  

---

## Technologies Used

- Java 17
- Spring Framework (spring-context)
- Maven
- XML Configuration

---

## How to Run

1. Run BeanFactoryApp.java to observe Lazy Loading.
2. Run ApplicationContextApp.java to observe Eager Loading.

---

Author:  
Poovarasan M
