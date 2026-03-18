package com.advanced.DSA.dataStructures.linear.stacks;

import java.util.Stack;

public class ValidParentheses {
    static boolean isValidParentheses(String s) {
        Stack<Character> stack = new Stack<>();
        // "{[()]}" == { '{','[', '(', ')', ']', '}' }
        for (char c : s.toCharArray()) {
            if (c=='{' || c=='[' || c=='(') {
                stack.push(c); // push opening brackets to the stack
            } else {
                if (stack.isEmpty()) {
                    return false;
                }
                char top = stack.pop();
                // in all the mismatch cases return false
                if (c=='}' && top != '{') return false;
                if (c==']' && top != '[') return false;
                if (c==')' && top != '(') return false;
            }
        }
        // the string is a valid parentheses, if all the brackets are removed
        // it is invalid even if one character is present in it(stack)
        // this will happen when there are mismatched brackets
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        String s1 = "{[()]}";
        String s2 = "{[(]})";
        String s3 = "{{[(";
        System.out.println(s1 + " -> "+(isValidParentheses(s1) ? "valid" : "invalid"));
        System.out.println(s2 + " -> "+(isValidParentheses(s2) ? "valid" : "invalid"));
        System.out.println(s3 + " -> "+(isValidParentheses(s3) ? "valid" : "invalid"));
    }
}
