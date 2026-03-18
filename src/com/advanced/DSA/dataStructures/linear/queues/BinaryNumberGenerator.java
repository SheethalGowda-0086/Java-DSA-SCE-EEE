package com.advanced.DSA.dataStructures.linear.queues;

import java.util.LinkedList;
import java.util.Queue;

public class BinaryNumberGenerator {
    public static void generateBinary1toN(int N) {
        Queue<String> q = new LinkedList<>();
        q.offer("1");
        while (N-- > 0) {
            String curr = q.poll();  // pop
            System.out.print(curr + " "); // print
            q.offer(curr + "0");  // concatenate 0 & push to queue
            q.offer(curr + "1");  // concatenate 1 & push to queue
        }
        System.out.println();  // offer = add(push) , poll = remove(pop)
    }
    public static void main(String[] args) {
        int N = 5;
        generateBinary1toN(N);
        generateBinary1toN(N=6);
        generateBinary1toN(N=10);
    }
}
