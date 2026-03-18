package com.basics.arrays.problems;

public class SparseMatrix {
    public static void main(String[] args) {
        int[][] matrix = {{0,8,3},
                          {0,0,1},
                          {1,0,0}};
        int rows = matrix.length;  // 3
        int columns = matrix[0].length; // 3
        int zeroCount = 0, nonzeroCount = 0;
        // traverse the matrix
        for (int i=0; i<rows; i++){
            for (int j=0; j<columns; j++){
                if (matrix[i][j] == 0){
                    zeroCount++;
                } else nonzeroCount++;
            }
        }
        if (zeroCount > nonzeroCount) {
            System.out.println("Sparse matrix");
        } else {
            System.out.println("not a Sparse matrix");
        }
    }
}
