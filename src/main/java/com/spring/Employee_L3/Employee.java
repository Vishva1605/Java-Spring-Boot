package com.spring.Employee_L3;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Lazy
//@Scope("prototype")
//@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
class Employee {
//    final Laptop laptop;
//    Employee(Laptop laptop){
//        System.out.println("Hi This is Employee Constructor");
//        this.laptop = laptop;
//    }
//    void work(){
//        laptop.compile(); // Here Laptop is a Singleton Scope and Employee also a singleton scope
//        System.out.println("Employee is working");
//    }
    // What if a Employee need a new laptop to do work each time so change the laptop to prototype;
    final ObjectProvider<Laptop> laptopProvider;
    Employee(ObjectProvider<Laptop> laptopProvider){
        this.laptopProvider = laptopProvider;
    }
    void work(){
        Laptop laptop = laptopProvider.getObject(); // new instance for each call
        laptop.compile();
        System.out.println("Employee is working in laptop = "+laptop);
    }
}
