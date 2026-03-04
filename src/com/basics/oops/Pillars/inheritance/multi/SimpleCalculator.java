package com.basics.oops.Pillars.inheritance.multi;
// grandparent class
public class SimpleCalculator {
    void add (int a, int b) {
        System.out.println(a+b);
    }
    void subtract(int a, int b) {
        System.out.println(a-b);
    }  // can access only 2 values-add & sub
}
// parent class
class AdvancedCalculator extends SimpleCalculator {
    void divide(int a, int b) {
        System.out.println(a/b);
    }
    void multiply(int a, int b) {
        System.out.println(a*b);
    } // can access 4 values - divide & mul - and also 2 from the previous class - add & sub
}
// child class
class SuperAdvancedCalculator extends AdvancedCalculator {
    void square(int x) {
        System.out.println(Math.pow(x,2)); // here x-base, 2-exponent
    }
    void cube(int x) {
        System.out.println(Math.pow(x,3)); // instead of writing x*x*x , we can make use of math library
    } // can access previous 4 values as well, and the present 2 values also - total 6 values

    public static void main(String[] args) {
        System.out.println("===============================");
        SimpleCalculator c1 = new SimpleCalculator();
        c1.add(2,3);
        c1.subtract(5,2);
        System.out.println("===============================");
        AdvancedCalculator c2 = new AdvancedCalculator();
        c2.divide(10,3);
        c2.multiply(4,5);
        c2.add(8,9);
        c2.subtract(3,2);
        System.out.println("===============================");
        SuperAdvancedCalculator c3 = new SuperAdvancedCalculator();
        c3.square(3);
        c3.cube(4);
        c3.add(10,8);
        c3.divide(20,4);
        c3.subtract(10,5);
        c3.multiply(3,3);
        System.out.println("===============================");
    }
}
