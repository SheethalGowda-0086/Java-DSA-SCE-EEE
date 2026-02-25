package com.basics.methods;

public class Example5 {
    static int hammingWeight(int n) {
        int count = 0;
        while (n != 0) {
            if ((n & 1) == 1) {
                count++;
            }
            n = n >> 1;
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println("Hamming weight(7): " + hammingWeight(7));
        System.out.println("Hamming weight(12): " + hammingWeight(12));
        System.out.println("HW-0-" + hammingWeight(0));
    }
}

