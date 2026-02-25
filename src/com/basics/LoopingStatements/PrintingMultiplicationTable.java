package com.basics.LoopingStatements;

public class PrintingMultiplicationTable {
    public static void main(String[] args) {
        for (int i=1; i<11; i++) {             //rows
            for (int j=1; j<11; j++) {        //columns
                // 1x1 = 1
                System.out.print(i + "x" + j + "=" + i*j + "\t");
            }
            System.out.println();  // to go to next line after completing 1 iteration of 1st loop and all 10 of 2nd loop.
        }
    }
}
  // outer loop will complete 1 iteration, by tht time inner loop would've completed all 10 iterations.
  // if there are 100 for loops,innermost loop will complete first. the outermost will finish at last.