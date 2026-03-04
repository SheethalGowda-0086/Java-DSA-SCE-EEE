package com.basics.threads;

public class SleepExample {
    public static void main(String[] args) throws InterruptedException{
        System.out.println("printing numbers 1 to 5:");
        for (int i=1; i<=5; i++) {
            System.out.println("printing number: "+i);
            Thread.sleep(2000);
        }
        System.out.println("successfully printed 1 to 5");
    }
}
/*
code explanation:
👉 here, the thread is paused for a fixed duration using sleep().
👉 the thread does not release any lock, and it resumes automatically after the given time.
👉 it will just interrupt the execution of the thread for that time.

 */