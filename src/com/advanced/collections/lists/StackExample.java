package com.advanced.collections.lists;

import java.util.Stack;

public class StackExample {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        stack.push(1);  // add elements by push()
        stack.push(2);
        stack.push(3);
        stack.push(4);
        System.out.println("Top element using peek: "+stack.peek()); // know the top element using peek()
        int top = stack.pop(); // remove elements by pop()
        System.out.println("Top element using peek: "+top);
        System.out.println("remaining stack: "+stack);
        System.out.println("top element using peek: "+stack.peek());
        System.out.println("size of stack: "+stack.size());
        System.out.println("stack is empty?: "+stack.empty());
    }
}
