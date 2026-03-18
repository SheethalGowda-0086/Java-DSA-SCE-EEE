package com.advanced.DSA.algos.searching;

import java.util.Scanner;

public class SquareRoot {
    public static int squareRoot(int n) {
        int s=0;
        int e=n;
        int ans = -1;
        while (s<=e) {
            int mid = s+(e-s)/2;
            int square = mid * mid;
            if(square == n) {
                return mid;
            } else if (square > n) {
                e = mid-1;  // just move to the left
            } else {
                ans = mid;  // store the ans and move to right for exact value.
                s = mid+1;
            }
        }
        return ans; // if we don't get ans, return approx
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number:");
        int n = sc.nextInt();
        int sqrt = squareRoot(n);
        System.out.println("the sqr root of "+n+" is: "+sqrt);
    }
}
