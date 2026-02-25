package com.basics.conditionalStatements;

import java.util.Scanner;

public class SwitchExample2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the day of the week");
        int day = sc.nextInt();
        switch (day) {
            case 1:                                 //case 1:
                System.out.println("Weekday");      // case 2:
                break;                              // case 3:
            case 2:                                 // case 4:
                System.out.println("Weekday");      // case 5:
                break;                              //System.out.println("Weekday")
            case 3:                                 // case 6:
                System.out.println("Weekday");      // case 7:
                break;                              //System.out.println("Weekend")
            case 4:
                System.out.println("Weekday");
                break;
            case 5:
                System.out.println("Weekday");
                break;
            case 6:
                System.out.println("Weekend");
                break;
            case 7:
                System.out.println("Weekend");
                break;
        }
    }
}
