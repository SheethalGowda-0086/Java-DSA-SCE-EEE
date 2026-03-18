package com.basics.arrays;

public class E3 {
    public static void main(String[] args) {
        int[] arr = {1,3,5,7,9}; // 1-Dimensional array
        System.out.println(arr.length);
        // 2D array or matrix or [Array of Arrays]
        int [][] matrix = {{1,2,3}, // 0th row
                           {4,5,6}, // 1st row
                           {7,8,9}}; // 2nd row
        // total no. of rows = length of the matrix
        System.out.println(matrix.length); // total no. of rows print agute
        System.out.println(matrix[0].length); // length of first row print agute(i.e. columns)
        for (int r=0; r< matrix.length; r++) {
            for (int c=0; c<matrix[0].length; c++) {
                System.out.print(matrix[r][c] + " ");
            }
            System.out.println();
        }
        // in 2D array of matrix = the rows are not equal
        // this type of array is called "JAGGED ARRAY"
        char[][] languages = {{'K','A','N','N','A','D','A'},
                              {'T','E','L','U','G','U'},
                              {'H','I','N','D','I'},
                              {'E','N','G','L','I','S','H'}};
        System.out.println(languages[0].length); // length of 1st row
        System.out.println(languages[3].length); // length of 4th row
        System.out.println(languages[1].length); // length of 2nd row

        // traversal in a jagged array
        for (int r=0; r< languages.length; r++) {         // row 0 - row 4
            for (int c=0; c<languages[r].length; c++) {
                System.out.print(languages[r][c] +" ");
            }
            System.out.println();
        }
        int[][] jagged = {{1,2,3,4,5,6},
                          {1,2,3,4},
                          {1}};
        System.out.println(languages[2].length); // length of 3rd row
        for (int r1=0; r1< jagged.length; r1++) {
            for (int c1=0; c1<jagged[r1].length; c1++) {
                System.out.print(jagged[r1][c1] + " ");
            }
            System.out.println();
        }
    }
}
