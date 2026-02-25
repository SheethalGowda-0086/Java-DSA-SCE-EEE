package com.basics.LoopingStatements;

public class DoWhileLoop {
    public static void main(String[] args) {
        int a = 100;
        do {                         // it will enter, execute once, and then check the condition while it exits.
            System.out.print(a + " ");
            a++;
        } while(a < 20);
    }
}
