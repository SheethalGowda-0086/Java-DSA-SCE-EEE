package com.advanced.DSA.dataStructures.linear.stacks;

import java.util.Stack;

public class IntegerStack {
    public static void main(String[] args) {
        Stack<Integer> integers = new Stack<>();
        integers.push(1);
        integers.push(2);
        integers.push(5);
        integers.push(7);
        System.out.println(integers.peek());
        System.out.println(integers.empty());
        System.out.println(integers.size());
    }
}
