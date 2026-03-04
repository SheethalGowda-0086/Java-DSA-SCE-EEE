package com.basics.oops.Pillars.inheritance.hybrid;
interface Sports {
    void play();
}
class Person {
    String name;
    Person(String name) {
        this.name=name;
    }
}
public class Student extends Person implements Sports { //  hybrid inheritance -> both extends & implements
    Student(String name) {
        super(name); // here we call the parent cls constructor
    }
    @Override
    public void play() {
        System.out.println(name + "plays football");
    }
    public static void main(String[] args) {
        Student student = new Student("ramu");
        student.play();
    }
}
