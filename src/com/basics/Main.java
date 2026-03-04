package com.basics;

public class Main {
    public static void main(String[] args) {
        int x = 30;
        char c = '*';
        double d = 6.5d;
        float f = 6.5f;
        byte b = 127;
        int _num = 2; // $ is allowed
        String r1= (2>3) ? "true" : "false";
        Boolean r2= (2>3) ? true : false;
        int r3= (2>3) ? 1 : 0;
        System.out.println(r1 + " " + r2 + " " + r3);
        System.out.println((2>3) ? 'T' : 'F');
        System.out.println(Thread.currentThread().getName());
    }
}
