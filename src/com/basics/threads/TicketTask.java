package com.basics.threads;

public class TicketTask implements Runnable{
    String task;
    TicketTask(String task) {
        this.task = task;
    }
    public void run() {
        System.out.println(task + "in progress.");
    }

    public static void main(String[] args) {
        Thread t1 = new Thread(
                new TicketTask("seat allocation")
        );
        Thread t2 = new Thread(
                new TicketTask("payment processing")
        );
        Thread t3 = new Thread(
                new TicketTask("SMS notification")
        );
        t1.start();
        t2.start();
        t3.start();
    }
}
/*
👉 implements runnable interface
👉 better design
👉 preferred by interviewers
👉 supports multiple inheritance via interface
 */
