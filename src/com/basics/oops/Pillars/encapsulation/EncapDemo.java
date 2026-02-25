package com.basics.oops.Pillars.encapsulation;

public class EncapDemo {
    public static void main(String[] args) {
        Employee e1 = new Employee();
        // use of setters
        e1.setId(103);
        e1.setEmail("xyz@gmail.com");
        System.out.println(e1.getId());
        System.out.println(e1.getEmail());
    }
}
