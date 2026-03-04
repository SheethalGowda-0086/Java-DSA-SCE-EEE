package com.basics.threads;

public class ATMtransaction extends Thread{
    public void run() {
        System.out.println("Processing ATM Transaction");
    }
    public static void main(String[] args) {
        ATMtransaction tx = new ATMtransaction();
        System.out.println("Thread state before start():"+tx.getState()); // NEW -> object created
        tx.start();
        System.out.println("Thread state after start():"+tx.getState()); // RUNNABLE
    }
}
/*
** code explanation:
👉 initially the thread is in the NEW state.
👉 after calling start(), it moves to RUNNABLE state, and it executes the run() method
👉 the exact timing of state change will depend on the JVM scheduler.
** points to remember:
👉 thread is created only once
👉 start() changes the state.
👉 thread cannot be restarted.
👉 final state is DEAD or TERMINATED.*

✅ Bullet points to remember: (for interviews and placements)
🟢  a thread can be created by extending the Thread class and overriding the run() method.
🟢  run() contains the task()
🟢  start() creates a new thread.
🟢  calling run() directy, (❌no concurrency)
 */