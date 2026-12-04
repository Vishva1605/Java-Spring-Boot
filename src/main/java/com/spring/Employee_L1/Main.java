package com.spring.Employee_L1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        Employee employee = context.getBean(Employee.class);
        employee.display();

        Employee e = new Employee();
        System.out.println(e==employee); // false;

        Employee e1 = context.getBean(Employee.class);
        System.out.println(e1==employee); // true , cuz the spring container internally used singleton scope.
    }
}
