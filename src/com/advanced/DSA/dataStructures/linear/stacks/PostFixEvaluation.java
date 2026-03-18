package com.advanced.DSA.dataStructures.linear.stacks;

import java.util.Stack;

public class PostFixEvaluation {
    static int evaluate(String exp) {
        Stack<Integer> stack = new Stack<>();
        for (char c : exp.toCharArray()) {
            if (Character.isDigit(c)) {
                stack.push(c-'0');  // stores the integer value
            } else {
                int b = stack.pop();
                int a = stack.pop();
                switch (c) {
                    case '+' -> stack.push(a+b);
                    case '-' -> stack.push(a-b);
                    case '*' -> stack.push(a*b);   // ( '->' use lambda expression, we can skip writing
                    case '/' -> stack.push(a/b);    // break statement
                }
            }
        }
        return stack.pop();  // the ans is top of the stack
    }
    public static void main(String[] args) {
        String exp1 = "23*54*+9-";
        System.out.println(evaluate(exp1));
        String exp2 = "45*32*+";
        System.out.println(evaluate(exp2));
    }
}
