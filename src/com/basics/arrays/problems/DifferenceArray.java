package com.basics.arrays.problems;

import java.util.Arrays;

public class DifferenceArray {
    public static void main(String[] args) {
        int n=5;
        int[] diff = new int[n]; // (0,0,0,0,0)
        int l=1;
        int r=3;
        int value = 10;
        diff[l]+=value;   // (0,10,0,0,0)
        if (r+l < n) {
            diff[r+1] -= value; // (0,10,0,0,-10)
        }
       //  System.out.println(Arrays.toString(diff));
        int[] result = new int[n];
        result[0] = diff[0];
        for (int i=1; i<n; i++) {
            result[i] = result[i-1]+diff[i];
        }
        System.out.println(Arrays.toString(result));
    }
}
