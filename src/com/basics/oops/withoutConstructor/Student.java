package com.basics.oops.withoutConstructor;

public class Student {
    // instance variable
    int USN;
    String name;
    int marks;
    void evaluateMarks() {
        if (marks > 45) {
            System.out.println(name + " has Passed");
        } else {
            System.out.println(name + " has Failed");
        }
    }

    public static void main(String[] args) {
        // object creation syntax: Classname obj = new Classname()
        Student s1 = new Student();
        s1.USN = 100;
        s1.name = "Sukesh";
        s1.marks = 43;
        Student s2 = new Student();
        s2.USN =101;
        s2.name = "murthy";
        s2.marks = 56;
        s1.evaluateMarks();
        s2.evaluateMarks();
    }


}
