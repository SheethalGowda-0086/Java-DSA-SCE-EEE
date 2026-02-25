package com.basics.LoopingStatements;

public class BreakStatement {
    public static void main(String[] args) {
        for (int i = 1; i < 5; i++) {  // it terminates the loop when the condition is reached.
            if (i == 3) {
                break;
            }
            System.out.println(i + " ");
        }
    }
}
