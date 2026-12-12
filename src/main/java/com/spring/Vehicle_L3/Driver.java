package com.spring.Vehicle_L3;

import org.springframework.beans.factory.annotation.Qualifier;

public class Driver {
    private final Vehicle vehicle;
    public Driver(Vehicle vehicle){
        this.vehicle = vehicle;
    }
    public void drive(){
        vehicle.start();
    }
}
