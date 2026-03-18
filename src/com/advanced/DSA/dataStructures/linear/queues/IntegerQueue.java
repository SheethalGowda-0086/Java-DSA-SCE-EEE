package com.advanced.DSA.dataStructures.linear.queues;

public class IntegerQueue {
    private static final int MAX_SIZE = 5;
    private int[] arr = new int[MAX_SIZE];
    private int front;
    private int rear;
    IntegerQueue () {
        front = rear = -1;  // initially when the queue is empty
    }
    public boolean isEmpty() {
        return (front == -1 && rear == -1);
    }
    public boolean isFull() {
        return (rear==MAX_SIZE-1);
    }
    public void enqueue(int data) {
        if (isFull()) {
            System.out.println("Queue is full. can't add elements");
            return;
        }
        if (isEmpty()) {
            front=0; rear=0;  // move front & rear to the zeroth index
        } else {
            rear++;   // if multiple elements -> add towards rear
        }
        arr[rear] = data;   // in all cases we always add near the rear
        System.out.println("Enqueued "+data+" to the queue");
    }
    public void dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty, can't remove data");
            return;
        } else if (front==rear) {  // if there is a single element
            front= rear = -1;  // move both front & rear to -1
        } else {
            front++;  // move to the next element in the queue
        }
    }
    public int getFront() {
        if (isEmpty()) {
            System.out.println("Empty Queue. No front element");
            return -1;
        }
        return arr[front];
    }
    public int getRear() {
        if (isEmpty()) {
            System.out.println("Empty Queue. No rear element");
            return -1;
        }
        return arr[rear];
    }
    public int size() {
        if (isEmpty()) {
            return 0;
        }
        return rear-front+1;
    }
    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty, ntg to display");
            return;
        }
        System.out.print("The Queue elements in FIFO order are: ");
        for (int i=front; i<=rear; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        IntegerQueue queue = new IntegerQueue();
        int[] arr={1,2,3,4,5,6,7,8,9,10};
        for (int x : arr) {
            queue.enqueue(x);
        }
        queue.display();
        System.out.println("Size: "+queue.size());
        System.out.println("Front element: "+queue.getFront());
        System.out.println("Rear element: "+queue.getRear());
        System.out.println(queue.isEmpty());
    }
}
