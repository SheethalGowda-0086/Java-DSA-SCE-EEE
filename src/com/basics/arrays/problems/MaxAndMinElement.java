package com.basics.arrays.problems;

import java.util.Arrays;

public class MaxAndMinElement {
    public static void main(String[] args) {
        int[] arr = {23,0,-2,45,56,100,6};
        int max = arr[0];   // we assume the first to be max
        int min = arr[0];  // we assume the first to be min
        for (int i=1; i<arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        System.out.println(Arrays.toString(arr));
        System.out.println("max value: "+ max + "\n" +"min value: "+min);
    }
}
