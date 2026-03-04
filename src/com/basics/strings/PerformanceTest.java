package com.basics.strings;

public class PerformanceTest {
    public static void main(String[] args) {
        long startTime = System.currentTimeMillis(); // t1
        StringBuilder builder = new StringBuilder("Java");
        for (int i=1;i<10000000; i++) {
            builder.append("DSA");
        }
        System.out.println("Builder time: "+ (System.currentTimeMillis()-startTime)+"ms");
        startTime = System.currentTimeMillis();
        StringBuffer buffer = new StringBuffer("Java");
        for (int i=1; i<10000000; i++) {
            buffer.append("DSA");
        }
        System.out.println("Buffer time: "+ (System.currentTimeMillis()-startTime)+"ms");
    }
}
