package com.advanced.DSA.dataStructures.linear.queues;

public class SlidingWindowProblem {
    public static void main(String[] args) {
        /*
        total windows formula -> n-K+1 -> 8-3+1 = '6'
        total windows = total length - window size + 1
         */
        int[] arr = {1,3,-1,-3,5,3,6,7};
        int K=3;
        for (int i=0; i<=arr.length-K; i++) {  // 0 to 8-3 = 5 (0-5) -> 6 windows
            int max = arr[i];
            for (int j=i; j<i+K; j++) {
                if (arr[j] > max){
                    max=arr[j];
                }
            }
            System.out.print(max + " ");
        }
    }
}
