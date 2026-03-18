package com.advanced.collections.queue;

import java.util.ArrayDeque;
import java.util.Deque;

// undo - redo operations
public class ArrayDequeExample {
    public static void main(String[] args) {
        // double - ended deque
        Deque<String> actions = new ArrayDeque<>();
        actions.addLast("user types A");
        actions.addLast("user types B");
        actions.addLast("user deletes B");
        System.out.println("initial actions: "+actions);
        System.out.println("undo action: "+actions.removeLast());
        System.out.println("remaining action: "+actions);
    }
}
