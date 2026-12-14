package com.spring.Employee_L3;

import org.springframework.context.annotation.*;

@Configuration
@ComponentScan
public class AppConfig {
    // We can use prototype like this and also under the component of a particular class.
//    @Bean
//    @Scope("prototype")
//    public Employee employee(Laptop laptop){
//        return new Employee(laptop);
//    }
}
