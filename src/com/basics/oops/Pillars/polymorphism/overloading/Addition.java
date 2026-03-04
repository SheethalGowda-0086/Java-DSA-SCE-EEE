package com.basics.oops.Pillars.polymorphism.overloading;

public class Addition {
    static void add(int a, int b) {
        System.out.println(a+b);
    }
    static void add(int a, int b, int c) {  // one way to achieve overloading- change no. of parameters
        System.out.println(a+b+c);
    }
    static void add(float a, float b) { // second way - change type of paramters
        System.out.println(a+b);
        System.out.println("Float");
    }
    static void add(double a, double b) {
        System.out.println(a+b);
        System.out.println("Double");
    }

    public static void main(String[] args) {
        add(1,2);
        add(1,2,3);
        add(3.14f, 4.23F);
        add(2.3456, 4.1234);
    }
}
// c/c++/java - by default decimals are double in nature
// want to dedicatedly call float - we write f/F