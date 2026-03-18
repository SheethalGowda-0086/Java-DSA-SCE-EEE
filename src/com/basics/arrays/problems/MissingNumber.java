package com.basics.arrays.problems;

public class MissingNumber {
    public static void main(String[] args) {
        int[] arr = {1,2,3,5};
        int n = arr.length + 1;
        int totalSum = n * (n+1)/2;
        int ArraySum = 0;
        for (int num : arr) {
            ArraySum += num;
        }
        System.out.println("array sum: "+ ArraySum);
        int missingNumber = totalSum - ArraySum;
        System.out.println("missing number: "+missingNumber);
    }
}
