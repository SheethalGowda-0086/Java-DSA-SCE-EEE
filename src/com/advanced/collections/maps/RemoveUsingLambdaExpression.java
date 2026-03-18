package com.advanced.collections.maps;

import java.util.ArrayList;
import java.util.Iterator;

public class RemoveUsingLambdaExpression {
    public static void main(String[] args) {
        ArrayList<Integer> nums = new ArrayList<>();
        nums.add(1);
        nums.add(11);
        nums.add(8);
        nums.add(12);
        nums.add(15);
        nums.add(2);
        System.out.println("before: "+nums);
        nums.removeIf(x -> x>10);
        System.out.println("after: "+nums);
    }
}
