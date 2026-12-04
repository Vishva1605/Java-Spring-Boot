package com.spring.Employee_L2;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean
    public Laptop laptop(){
        return new Laptop();
    }
    @Bean
    public Employee employee(Laptop laptop){
        return new Employee(laptop);
    }
}
