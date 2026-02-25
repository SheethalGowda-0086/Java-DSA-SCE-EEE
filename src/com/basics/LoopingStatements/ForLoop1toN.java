package com.basics.LoopingStatements;

public class ForLoop1toN {
    public static void main(String[] args) {
        int n = 10;
        for (int i=1; i<=n; i++) {
            System.out.print(i + "\t"); // \t = tab space = 4spaces
        }
        System.out.println();  // if empty out statement is gvn, o/p goes to the next line.
        for (int i=n; i>=1; i--) {
            System.out.print(i + "\t");
        }
    }
}
