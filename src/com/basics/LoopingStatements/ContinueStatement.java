package com.basics.LoopingStatements;

public class ContinueStatement {
    public static void main(String[] args) {
        for (int i = 1; i < 5; i++) {
            if (i == 3) {
                continue;
            }
            System.out.println(i + " ");
        }
    }
}
/* continue statement skips the current value and
   goes to the beginning of the loop for the next value. */