package com.basics.oops.Pillars.inheritance.single;

public class person {
    // int x;
    String name;
    person(String name) {
        this.name = name;
    }
}
class Student extends person {
    int rollNo;
    Student(int rollNo, String name) {
        super(name);  // data is taken from parent class
        // super.x;
        this.rollNo= rollNo; // data from this(child) class only is taken.
    }
    void display() { // method to display
        System.out.println(rollNo + " " + name);
    }

    public static void main(String[] args) {
        Student student = new Student(101, "Suman"); // create a new object.
        student.display();
    }
}
