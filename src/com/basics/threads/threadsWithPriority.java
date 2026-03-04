package com.basics.threads;
// 3 imp questions - maxPriority, minP, normalP
//maxP = 10, minP = 1, NormP = 5
public class threadsWithPriority extends Thread{
    public void run() {
        for (int i=1; i<=3; i++) {
            System.out.println(Thread.currentThread().getName()+"| priority: "+Thread.currentThread().getPriority());
        }
    }

    public static void main(String[] args) {
        threadsWithPriority t1 = new threadsWithPriority();
        threadsWithPriority t2 = new threadsWithPriority();
        threadsWithPriority t3 = new threadsWithPriority();
        t1.setName("low priority thread");
        t2.setName("medium priority thread");
        t3.setName("high priority thread");
        t1.setPriority(Thread.MIN_PRIORITY);
        t2.setPriority(Thread.NORM_PRIORITY);
        t3.setPriority(Thread.MAX_PRIORITY);
        // t1.setPriority(11); // IllegalArgumentException
        t1.start();
        t2.start();
        t3.start();
    }
}
/* points to remember:
👉thread priority is only a suggestion to the JVM or scheduler.
👉higher priority doesn't guarantee earlier order of execution.
👉higher priority threads may get more CPU time by the scheduler.
👉the actual behavior depends on JVM and operating system.
 */
