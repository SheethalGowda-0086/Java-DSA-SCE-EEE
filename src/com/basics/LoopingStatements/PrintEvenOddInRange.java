package com.basics.LoopingStatements;

import java.util.Scanner;

public class PrintEvenOddInRange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number:");
        int n = sc.nextInt();
        int i = 1;
        while (i <= n) {                           // (i<n) -> it executes only till the previous last number.
            if (i % 2 == 0) {                       // (n>0) -> it executes and prints in the reverse order, ex.20 to 1
                System.out.println(i + " is even");
            } else {
                System.out.println(i + " is odd");
            }
            i++;
        }
    }
}
