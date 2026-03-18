package com.advanced.DSA.dataStructures.linear.linkedLists.interviewQuestions.cycleDetection;
class Node {
    int data;
    Node next;
    Node(int data) {
        this.data=data;
    }
}
public class FloydsCycleDetection {
    static Node head;
    static void createList() {
        head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        // head.next.next.next.next = null;  // 4 -> null(no cycle)
        head.next.next.next.next = head.next;  // 4 -> 2 (cycle)

    }
    static boolean hasCycle() {
        Node fast = head;
        Node slow = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;   // move 1 step
            fast = fast.next.next;  // move 2 steps
            if (slow == fast) {  // if slow & fast meet -> cycle exists
                return true;
            }
        }
        return false;  // if loop ends and they don't meet -> cycle doesn't exist
    }
    public static void main(String[] args) {
        createList();
        System.out.println(hasCycle() ? "cycle detected" : "no cycle");
    }
}
