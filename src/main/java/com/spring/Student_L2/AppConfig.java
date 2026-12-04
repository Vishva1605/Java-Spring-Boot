package com.spring.Student_L2;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean
    public Student student(Laptop laptop){
        return new Student(laptop);
    }
    @Bean
    public Laptop laptop(){
        return new Laptop();
    }
}
