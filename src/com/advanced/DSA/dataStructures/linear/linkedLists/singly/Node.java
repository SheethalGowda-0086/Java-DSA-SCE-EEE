package com.advanced.DSA.dataStructures.linear.linkedLists.singly;
class LinkedLists{
    Node head;   // starting node of the list -> only access point
    private int size;
    LinkedLists() {
        size=0;  // initially list=empty, so size is zero
    }
    public class Node {
        String data;   // the data of the node -> string type
        Node next;   // the address of the next node -> node type
        Node(String data) {
            this.data=data;
            this.next=null;  // initially the node is connected to null
            size++;   // increment the size, as a node is created
        }
    }
    public void printList() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp=temp.next;
        }
        System.out.println("null");
    }
    public void addFirst(String data) {
        // create a new node
        Node newNode = new Node(data);
        // point the next node of new node to the head
        newNode.next= head;
        // this new node is the new head of the list
        // point the head to this newNode
        head=newNode;
    }
    public void addLast(String data) {
        // create a new node
        Node newNode = new Node(data);
        // if the list is empty head will point to null
        if (head==null) {
            head=newNode;  // the newNode becomes the head of the list
            return;
        }
        // for multiple elements -> we need to find the last(tail) node
        Node last = head;
        while (last.next != null) {
            last = last.next;
        }
        // after this loop is over we will be standing at last node
        // print the last node next to the newNode
        last.next = newNode;
    }
    public void removeFirst() {
        // to check if it's a empty list->gv a msg to the user & return to main
        if (head==null) {
            System.out.println("empty list: can't remove head");
            return;
        }
        // single or multiple elements
        // for a single element -> if deleted -> head becomes null
        // for multiple element -> if deleted -> head is the next element
        head = this.head.next;
        size--;  // bcoz the size is decremented when deleted/removed
    }
    public void removeLast() {
        // to check if it's a empty list->gv a msg to the user & return to main
        if (head==null) {
            System.out.println("empty list: can't remove tail");
            return;
        }
        // single element
        if(head.next==null) {
            head=null;
            size--; // coz one node deleted
            return;
        }
        // for multiple elements, we need to find 2nd last and last nodes.
        // we use two pointer approach
        Node secondLast = head;
        Node last = head.next;
        while (last.next != null) {
            secondLast = last;
            last=last.next;
        }
        // after this loop is over, we will be at the crct
        // 2nd last & last nodes respectively
        secondLast.next=null;
        // the last node will be deleted by JVM
        size--;
    }
    public void deleteTargetNode(String target) {
        // to check if it's a empty list->gv a msg to the user & return to main
        if (head==null) {
            System.out.println("empty list: can't remove target");
            return;
        }
        // case where head itself is the target node
        if (head.data.equals(target)) {
            head = head.next;  // move the head to next or 2nd node
            size--;
            return;
        }
        // case where the target is anywhere else in the list
        // two pointer approach
        Node previous = null;
        Node current = head;
        while (current != null && !current.data.equals(target)) {
            previous=current;
            current=current.next;
        }
        // check for null -> then we pass a msg -> target not found
        if (current==null) {
            System.out.println("target not found");
        }
        // if found -> make adjustments to the nodes and pointers
        previous.next = current.next;
        size--;
    }
    public static void main(String[] args) {
        LinkedLists sll = new LinkedLists();
        sll.addFirst("ECE");
        sll.addFirst("&");
        sll.addFirst("EEE");
        sll.addFirst("6th semester");
        sll.addFirst("This is");
        sll.printList();
        sll.addLast("Java");
        // sll.printList();
        sll.addLast("DSA");
        sll.addLast("Training by");
        sll.addLast("Tripillar");
        sll.addLast("Solutions");
        sll.printList();
        sll.removeFirst();
        sll.printList();
        sll.removeLast();
        sll.printList();
        sll.deleteTargetNode("Java");
        sll.printList();
    }
}


