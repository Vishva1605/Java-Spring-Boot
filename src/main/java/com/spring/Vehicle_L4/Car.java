package com.spring.Vehicle_L4;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier
class Car implements Vehicle{
    public void start(){
        System.out.println("Car is Started");
    }
}
