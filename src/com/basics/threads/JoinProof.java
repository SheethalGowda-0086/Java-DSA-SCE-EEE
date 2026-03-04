package com.basics.threads;

public class JoinProof {
    static class Task extends Thread {
        public void run() {
            try {
                Thread.sleep(1500);
            } catch (Exception e) {
            }
            System.out.println("this child task or thread has finished ");
        }
    }
    public static void main(String[] args) throws Exception {
        Task t = new Task();
        t.start(); // no guaranteed wait
        t.join(); // guaranteed wait to finish the child thread
        System.out.println("customer has started eating!!");
    }
}
