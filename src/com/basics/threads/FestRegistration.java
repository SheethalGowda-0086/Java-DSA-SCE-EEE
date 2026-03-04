package com.basics.threads;

public class FestRegistration {
    // form fill-up
    static class FormFilling extends Thread {
        public void run() {
            System.out.println("form filling started");
        }
    }
    // upload docs
    static class DocsUpload extends Thread {
        public void run() {
            System.out.println("docs upload started");
        }
    }
    // Email notification
    static class EmailNotification extends Thread{
        public void run() {
            System.out.println("email notification sent");
        }
    }
    public static void main(String[] args) {
            FormFilling t1 = new FormFilling();
            DocsUpload t2 = new DocsUpload();
            EmailNotification t3 = new EmailNotification();
            t1.start();
            t2.start();
            t3.start();
    }
}
/*
1. POINTS TO REMEMBER;
👉 java prgm starts with one main thread.
👉 output order is never guaranteed.
👉 threads allow "parallel execution."-> concurrency
👉  threads share the same memory.
👉 improves the performance and responsiveness
👉 when start() is called, the JVM creates a new thread
👉 when run() is called directly, there is no concurrency.
2. PROCESS vs THREAD
👉 process is a running prgm
👉 thread is a path of execution inside the prgm.
👉 a process has its own memory.
 */
