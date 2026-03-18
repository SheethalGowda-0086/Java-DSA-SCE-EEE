package com.basics.arrays;

public class E7 {

    // Varargs -> "..." for an array (it internally uses an arrays)

    public static void display(int... arr) {
        for (int n : arr) {
            System.out.print(n + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] array = {0,9,1,2,3,6};
        display(array);
    }

}
