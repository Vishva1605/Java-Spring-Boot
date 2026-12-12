package com.spring.Vehicle_L3;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class AppConfig {
    @Bean
    @Primary
    public Vehicle bike(){
        return new Bike();
    }
    @Bean
    @Qualifier
    public Vehicle car(){
        return new Car();
    }
//    @Bean
//    public Driver driver(@Qualifier("car") Vehicle vehicle){
//        return new Driver(vehicle);
//    }
@Bean
public Driver driver(Vehicle vehicle){
    return new Driver(vehicle);
}
}
