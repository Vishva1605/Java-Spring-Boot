package com.spring.Employee_L2;

public class Employee {
    private final Laptop laptop;

    public Employee(Laptop laptop) {
        this.laptop = laptop;
    }
    public void work(){
        laptop.code();
    }
}
