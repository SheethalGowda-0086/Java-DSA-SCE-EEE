package com.basics.oops.Pillars.inheritance.single;

public class Employee {
    int id;
    String name;
    Employee(int id, String name) {
        this.id = id;
        this.name = name; // shortcut to create constructor->code->generate->constructor and press ok.
    }
}
class Lecturer extends Employee{
    String subject;
    Lecturer(int id, String name, String subject) {
        super(id, name); // only one constructor call is allowed, so call all the arguments in the same line.
        this.subject = subject;
    }
    void details() {
        System.out.println(id + " " + name + " " + subject);
    }

    public static void main(String[] args) {
        Lecturer lecturer = new Lecturer(23, "Vidya", "maths");
        lecturer.details();
    }

}
