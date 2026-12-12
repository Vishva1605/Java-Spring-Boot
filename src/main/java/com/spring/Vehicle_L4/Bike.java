package com.spring.Vehicle_L4;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
class Bike implements Vehicle{
    public void start(){
        System.out.println("Bike is Started");
    }
}
