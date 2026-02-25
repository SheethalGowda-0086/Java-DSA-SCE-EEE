package com.basics.patterns;

public class HeartStaticPattern {
    public static void main(String[] args) {
        for (int r=0; r<6; r++) {    //rows
            for (int c=0; c<7; c++) {  //columns
                if (r==0 && c%3!=0 || r==1 && c%3==0 || r-c==2 || r+c == 8) {  //conditions of each r and c.
                    System.out.print(" * ");
                } else {
                    System.out.print("   ");
                }
            }
            System.out.println();
        }
        System.out.println("Reverse heart: 1");
        for (int r=0; r<6; r++) {    //rows
            for (int c=0; c<7; c++) {  //columns
                if (r==5 && c%3!=0 || r==4 && c%3==0 || r-c==-3 || r+c == 3) {  // (r-c) has a diff value, i.e(-3)
                    System.out.print(" * ");
                } else {
                    System.out.print("   ");
                }
            }
            System.out.println();
        }
        System.out.println("Reverse Heart: 2");
        for (int r=0; r<6; r++) {    //rows
            for (int c=0; c<7; c++) {  //columns
                if (r==5 && c%3!=0 || r==4 && c%3==0 || c-r==3 || r+c == 3) {  //(c-r) has a diff value, i.e(3)
                    System.out.print(" * ");
                } else {
                    System.out.print("   ");
                }
            }
            System.out.println();
        }
    }
}

// both (r-c) and (c-r) print the same output, we can use any one.