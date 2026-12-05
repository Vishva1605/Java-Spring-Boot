package com.spring.Vehicle_L3;

public class Driver {
    private final Vehicle vehicle;
    public Driver(Vehicle vehicle){
        this.vehicle = vehicle;
    }
    public void drive(){
        vehicle.start();
    }
}
