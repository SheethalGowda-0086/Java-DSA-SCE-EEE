package com.basics.patterns;

public class PyramidDynamicPattern {
    static void pyramid(int n) {
        for (int i=1; i<=n; i++) {      // rows
            // 1st loop for spaces
            for (int j = 1; j <= (n - i); j++) {
                System.out.print("  ");
            }
            // 2nd loop for stars.
            for (int k = 1; k <= (2 * i - 1); k++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        pyramid(5);
    }
}
