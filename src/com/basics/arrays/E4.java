package com.basics.arrays;

public class E4 {
    public static void main(String[] args) {
        int[][] numbers = {{1,2,3,4,5},
                          {1,2,3},
                          {1}};
        for (int[] x : numbers) {
            for (int n : x) {
                System.out.print(n + " ");
            }
            System.out.println();
        }
        char[][] name = {{'S','H','A','R','A','T','H'},
                        {'S','W','A','M','I'},
                        {'V','I','J','A','Y'},
                        {'V','A','R','U','N'}};
        for (char[] ch : name) {
            for (char c : ch) {
                System.out.print(c + " ");
            }
            System.out.println();
        }
        boolean[][] data = {{true,false,true},
                            {false},
                            {true,true}};
        for (boolean[] bool : data) {
            for (boolean b : bool) {
                System.out.print(b + " ");
            }
            System.out.println();
        }
    }
}
