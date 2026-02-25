package com.basics.oops.withConstructor;

public class Student {
    // instance variable
    int USN;
    String name;
    int marks;
    static String college = "snpsu";
    // anything which is same for all the objects, need not be initialized again and again.
    // it shd be declared static and declared at class level. Ex. wifi pass, clg name, company name
    // to avoid code duplication and improve efficiency.
    Student(int USN, String name, int marks) {  // we create parametrized constructor
        this.USN = USN;                         // then the default constructor gets deleted/destroyed.
        this.name = name;
        this.marks = marks;             // constructor created-> it forces the user to give the details all in one line.
    }
    void evaluateMarks() {
        if (marks > 45) {
            System.out.println(name + " has Passed");
        } else {
            System.out.println(name + " has Failed");
        }
    }
    void studentDetails() {
        System.out.println(name + "-" + USN + "-" + marks + "-" );
    }

    public static void main(String[] args) {
        // object creation syntax: Classname obj = new Classname()
        Student s1 = new Student(101, "Ramesh", 41);
        Student s2 = new Student(102, "rakesh", 65);
        s1.evaluateMarks();
        s2.evaluateMarks();
        s1.studentDetails();
        s2.studentDetails();
    }
}
// instead of writing so many lines for USN, marks, name, we can create smaller code
// most imp use of constructor -> it reduces code duplication.