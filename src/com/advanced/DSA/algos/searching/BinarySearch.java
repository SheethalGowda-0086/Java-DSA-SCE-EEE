package com.advanced.DSA.algos.searching;

import java.util.Arrays;

public class BinarySearch {
    public static int binarySearch(int[] arr,int key){
        int s=0, e= arr.length-1;
        // base case // edge case // corner case
        while (s<=e) {
            int mid = s+(e-s)/2;
            if (arr[mid] == key) {
                return mid;
            }
            else if (arr[mid] < key) {
                // move to the right of mid
                s=mid+1;
            } else e=mid-1; // move to the left of mid
        }
        return -1; // return an invalid index for no key found.
    }

    public static void main(String[] args) {
        int[] arr = {2,4,6,8,10,12,24,36,48,60};
        int key = 48;
        int index = binarySearch(arr,key);
        if (index == -1) {
            System.out.println(key + " is not present in the array: "+ Arrays.toString(arr));
        } else {
            System.out.println(key + " is present at index "+index+" in the array: "+Arrays.toString(arr));
        }
    }
}
