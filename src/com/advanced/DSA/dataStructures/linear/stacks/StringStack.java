package com.advanced.DSA.dataStructures.linear.stacks;

//  when u hv to create ur own array, this method can be used
public class StringStack {
    private static final int MAX_SIZE = 10;
    private String[] arr = new String[MAX_SIZE];
    private int top = -1;  // initially the stack is empty.
    public boolean isempty() {
        return top == -1;
    }
    public boolean isfull() {
        return top == MAX_SIZE-1;
    }
    public void push (String data) {
        if(isfull()) {
            System.out.println("Stack Overflow: can't add more elements");
            return;
        }
        arr[++top] = data;  // increment the top and add the element at that index.
        System.out.println("The string " +data+ " was pushed to the stack");
    }
    public String pop() {
        if (isempty()) {
            System.out.println("Stack Underflow: can't pop elements");
            return null; // bcoz it is a string , we return null;
        }
        String popped = arr[top--];
        return popped;
    }
    public void dispaly() {
        if (isempty()) {
            System.out.println("Stack underflow: can't display anything");
            return;
        }
        System.out.println("The stack elements from top to bottom (LIFO): ");
        for (int i=top; i>0; i--) {
            System.out.println(arr[i] + " ");
        }
        System.out.println();
    }
    public String peek() {
        if (isempty()) {
            System.out.println("Stack Underflow: no top element");
            return null;
        }
        return arr[top];
    }
    public int size() {
        // no  element, one element, multiple elements
        return top+1;  // one formula for all cases.
    }

    public static void main(String[] args) {
        StringStack stack = new StringStack();
        // stack.pop();
        stack.push("Mungaru Male");
        stack.push("Milana");
        stack.push("Gaalipata");
        System.out.println(stack.peek());
        String popped = stack.pop();
        System.out.println("Popped " + popped);
        System.out.println("size: "+stack.size());
    }
}
