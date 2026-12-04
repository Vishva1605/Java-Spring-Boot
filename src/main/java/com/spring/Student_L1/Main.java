package com.spring.Student_L1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        Student student = context.getBean(Student.class);
        student.study();

        Student s1 = context.getBean(Student.class);
        Student s2 = context.getBean(Student.class);
        System.out.println(s1==s2);
    }
}
