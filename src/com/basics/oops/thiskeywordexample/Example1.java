package com.basics.oops.thiskeywordexample;

public class Example1 {
    // instance varible
    int i;
    void change(int i) { // or (int x)
        // to remove ambiguity or confusion, this keyword is used.
        this.i=i; //  (i=x)->can be used  // i=i creates confusion and the compiler goes to fall back value, i.e(0)->output.
    }                   // in this case "this" keyword is used.
    void display() {
        System.out.println("The value of i is: " + i);
    }

    public static void main(String[] args) {
        Example1 obj = new Example1();
        obj.change(10);
        obj.display();
    }
}
