package com.basics.arrays.problems;

public class TwoSum {
    public static void main(String[] args) {
        int[] arr = {2,7,11,13};
        int target = 15;
        for (int i=0; i<arr.length; i++) {
            for (int j=i+1; j<arr.length; j++) {
                if (arr[i]+arr[j] == target) {
                    System.out.println("indices: "+i+", "+j);
                    System.out.println("values: "+arr[i]+", "+arr[j]);
                }
            }
        }
    }
}
