package com.basics.exceptions;

public class E3 {
    static void checkAge(int age) {
        if (age >= 18) {
            System.out.println("Access Granted - eligible");
        } else { // if throw keyword is used then, if the condition fails, the next line will never execute.
            throw new RuntimeException("access denied - not eligible");
        }
        System.out.println("user starts the app!"); // even after the if condition fails, the compiler executes this line.
    }
    public static void main(String[] args) {
        checkAge(19);
        checkAge(12);
    }
}
