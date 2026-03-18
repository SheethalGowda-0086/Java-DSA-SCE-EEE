package com.advanced.DSA.algos.searching;

public class MaxMinIntegerValue {
    public static void main(String[] args) {
        System.out.println("Max integer value: "+Integer.MAX_VALUE);
        System.out.println("Min integer value: "+Integer.MIN_VALUE);
        System.out.println("MaxInteger + 1: "+ (Integer.MAX_VALUE+1));
        System.out.println("MinInteger - 1: "+ (Integer.MIN_VALUE-1));
    }
}
/*
  s = max_value
  e = max_value+1
  mid = (s+e)/2 = -ve (out of bounds)
  optimal form -> mid = s + (e-s)/2;
 */