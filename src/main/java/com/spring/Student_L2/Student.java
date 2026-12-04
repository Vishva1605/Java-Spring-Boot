package com.spring.Student_L2;

public class Student {
    private final Laptop laptop;
    public Student(Laptop laptop){
        this.laptop = laptop;
    }
    public void study(){
        laptop.code();
        System.out.println("Student is Studying");
    }
}
