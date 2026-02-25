package com.basics.conditionalStatements;

import java.util.Scanner;

public class NestedIfElse {
    public static void main(String[] args) {
        // Nesting - condition inside condition
        // given a number
        /*
        if it is EVEN -> whether it is divisible by 4 or not
        if it is ODD -> whether it is divisible by 3 or not
         */
        // object -> Classname obj = new Classname();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any number:");
        int n = sc.nextInt();

        if (n % 2 == 0) {
            if (n % 4 ==0) {
                System.out.println(n + " is even and div by 4");
            } else {
                System.out.println(n + " is even and not div by 4");
            }
        } else {
            if (n % 3 == 0) {
                System.out.println(n + " is odd and div by 3");
            } else {
                System.out.println(n + " is odd and not div by 3");
            }
        }
    }
}
