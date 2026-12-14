package com.spring.Employee_L3;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        // here without @Lazy anotation the spring creates the container and register the bean at start using component scan
        // but with @Lazy the spring will create the bean when the bean is needed.
        var context = new AnnotationConfigApplicationContext(AppConfig.class);
        System.out.println("Hi I am Spring Boot");
        Employee e1 = context.getBean(Employee.class);
        Employee e2 = context.getBean(Employee.class);
        e1.work();
        e2.work();
        System.out.println(e1);
        System.out.println(e2);
        System.out.println(e1==e2);
    }
}
