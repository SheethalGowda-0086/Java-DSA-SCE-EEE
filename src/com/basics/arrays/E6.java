package com.basics.arrays;

import java.util.Arrays;

public class E6 {
    public static void main(String[] args) {
        // some spcl array methods;
        int[] arr = {100,200,300,400,500};
        System.out.println(Arrays.toString(arr)); // converts the array into a String and prints them in 1 line.
        int [] arr2 = new int[arr.length];
        System.out.println(Arrays.toString(arr2));

        // copy the contents of one array into another.
        // method 1 - taking a traditional for loop
        for (int i=0; i<arr.length; i++) {
            arr2[i] = arr[i];  // dest[i] = src[i]
        }
        System.out.println(Arrays.toString(arr2));

        // method 2 - by using arraycopy(5 arguments)
        int[] arr3 = new int[arr2.length]; // 0,0,0,0,0
        // 5 args = src, srcPos, dest, destPos, length
        System.arraycopy(arr2, 0, arr3, 0, arr2.length);
        System.out.println(Arrays.toString(arr3));

        // method 3 - by using a clone() method
        int[] arr4 = arr3.clone();
        System.out.println(Arrays.toString(arr4));
    }
}
