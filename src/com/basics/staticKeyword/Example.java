package com.basics.staticKeyword;

public class Example {
    // static belongs to stack memory
    // no objects are needed for it.
    // the static block executes with the class before main().
    // if there are one or more static blocks-execution is from top to bottom order.
    static int x=2;
    static {
        System.out.println("open the system");
    }
    public static void main(String[] args) {
        System.out.println("SNPSU ECE_EEE-2027");
        System.out.println(x);
    }
    static {
        System.out.println("Start the app");
        System.out.println("Internet.start()");
        System.out.println("files.open()");
    }
}
