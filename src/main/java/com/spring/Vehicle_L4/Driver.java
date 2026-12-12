package com.spring.Vehicle_L4;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
class Driver {
    private final Vehicle vehicle;
//    Driver(Vehicle vehicle){
//        this.vehicle = vehicle;
//    }
    Driver(@Qualifier("car") Vehicle vehicle){
        this.vehicle = vehicle;
    }
    void drive(){
        vehicle.start();
    }
}
