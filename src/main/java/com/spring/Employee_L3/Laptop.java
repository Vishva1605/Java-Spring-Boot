package com.spring.Employee_L3;

import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Lazy
@Scope("prototype")
public class Laptop {
    Laptop(){
        System.out.println("Hi This is Laptop Constructor");
    }
    void compile(){
        System.out.println("Laptop compiles code");
    }
}
