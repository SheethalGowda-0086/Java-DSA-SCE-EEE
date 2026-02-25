package com.basics.methods;

public class Example1 {
    // to access methods without objects, we use static
    static void add(int a, int b) {    //method definition
        // a,b -> parameters
        // the variables in a method are called parameters.
        System.out.println(a + b);
    }

    public static void main(String[] args) {
        // Example1 obj = new Example1(); // there's no need of creating object if we use static.
        add(1,2); // method call -> 1,2(arguments)
        // the actual values passed during method.(arguments)
        // call are arguments.
    }
}
