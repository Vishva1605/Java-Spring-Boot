package com.spring.DI_And_IOC;

// Loose Coupling

public class ManualWay {
    public static void main(String[] args) {
        // Inversion of Control : we don't need to create objects manually let IoC handle it.
        Driver ramesh = new Driver(new Bike());
        ramesh.drive();
        Driver suresh = new Driver(new Car());
        suresh.drive();
    }
}
//Dependency Injection : it needs [Dependent class, Dependency abstraction, Dependency Implementation, Injection Mechanism]

// Dependent class
class Driver{
    Vehicle vehicle;
    // Injection mechanism : we can do this through (constructor Injection,setter Injection and Field Injection(@autowired));
    public Driver(Vehicle vehicle){
        this.vehicle = vehicle;
    }
    public void drive(){
        vehicle.start();
        System.out.println("Driver Started Driving");
    }
}

// Dependency abstraction
interface Vehicle{
    void start();
}

// Dependency Implementation
class Bike implements Vehicle{
    @Override
    public void start(){
        System.out.println("Bike Engine Started");
    }
}
class Car implements Vehicle{
    @Override
    public void start(){
        System.out.println("Car Engine Started");
    }
}