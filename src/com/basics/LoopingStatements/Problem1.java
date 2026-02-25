package com.basics.LoopingStatements;

public class Problem1 {
    public static void main(String[] args) {
        int a=10;
        int b=20;
        System.out.println(++a + ++b);
        for (int i=1; i<5; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
        for (int i=1; i<5; ++i) {
            System.out.print(i + " ");
        }
    }
}
/* in looping statements i++ or ++i , it doesn't matter.
    but in variables, it matters.
    i++/i-- -> original value is taken for execution and then the value is inc/decremented.
    ++i/--i -> first the value is inc/decremenetd and then the new value is taken for execution. */