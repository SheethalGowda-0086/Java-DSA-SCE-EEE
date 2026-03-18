package com.basics.arrays.problems;

import java.util.Arrays;

// even nums on LHS, odd nums on RHS
public class ArrayPartitioning {
    public static void main(String[] args) {
        int[] arr = {3,8,5,1,18,6};
        System.out.println(Arrays.toString(arr));
        int l=0;
        int r= arr.length-1;
        while (l < r) {
            if (arr[l] % 2 == 0)
                l++;  // if even numbers are at crct place, move right.
            if (arr[r] % 2 != 0)
                r--;   // if odd nums are a crct place, move left.
            if (l < r) {
                int temp = arr[l];  // if they aren't at crct place, swap them.
                arr[l] = arr[r];
                arr[r] = temp;
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}
