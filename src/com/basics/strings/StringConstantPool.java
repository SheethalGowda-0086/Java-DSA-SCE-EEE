package com.basics.strings;

public class StringConstantPool {
    public static void main(String[] args) {
        // they hv the same literal value-java
        // they point to the same obj in heap.
        String s1 = "java";
        String s2= "java";
        System.out.println(s1==s2); // == -> compares the objects, hence s1==s2=true.
        String s3 = new String("java");
        System.out.println(s1 == s3); // == -> compares the objects, hence s1==s3=false (bcoz diff objects).
        System.out.println(s1.equals(s3)); // .equals compares only the values, not objects, hence s1.=s3=true.
    }
}
