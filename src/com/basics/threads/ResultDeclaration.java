package com.basics.threads;

public class ResultDeclaration {
    synchronized void declareresult() throws Exception {
        System.out.println("Admin waiting for approval..");
        wait();
        System.out.println("Exam result declared");
    }
    synchronized void approval() {
        notify();
    }
    public static void main(String[] args) throws Exception{
        ResultDeclaration rd = new ResultDeclaration();
        new Thread(() -> {
            try {
                rd.declareresult();
            } catch (Exception e) {}
        }).start();
        Thread.sleep(2000);
        new Thread(()-> rd.approval()).start();
    }
}
