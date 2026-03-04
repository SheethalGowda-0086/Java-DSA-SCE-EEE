package com.basics.oops.Pillars.abstraction.abstractClasses;
abstract class Vehicle {
    // 👉two types of methods:
    // 1. Normal or concrete method -> where we can write or define the body.
    void vehicle_type() {
        System.out.println("Two wheeler or four wheeler");
    }
    // 2. Abstract method -> in abstract method,body cannot be defined.
    abstract void start();
    // this will be defined in the child class
    // ✅if there are only abstract methods in the class-> 100% abstraction
    // ❌if there is even 1 normal method-> not 100% abstraction
}
class Meteor350 extends Vehicle {
    @Override
    void start() {
        System.out.println("Meteor starts with self.");
    }
}
class Tatahexa extends Vehicle {
    @Override
    void start() {
        System.out.println("Hexa starts with key.");
    }
}
class Demo {
    public static void main(String[] args) {
        Meteor350 bike = new Meteor350();
        Tatahexa car = new Tatahexa();
        bike.start();
        bike.vehicle_type();
        car.start();
        car.vehicle_type();
    }
}
