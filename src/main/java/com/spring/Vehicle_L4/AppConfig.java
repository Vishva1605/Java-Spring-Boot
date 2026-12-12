package com.spring.Vehicle_L4;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
@ComponentScan
class AppConfig {
//    @Bean
//    @Primary
//    Vehicle bike(){
//        return new Bike();
//    }
//    @Bean
//    @Qualifier
//    Vehicle car(){
//        return new Car();
//    }
//    @Bean
//    Driver driver(Vehicle vehicle){
//        return new Driver(vehicle);
//    }
}
