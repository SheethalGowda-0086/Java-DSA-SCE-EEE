package com.basics.arrays;

import com.basics.oops.Pillars.inheritance.hybrid.Student;

// arrays of objects-{students} {interns} {books} {pens} {bikes}
class student {
    String name;
    int USN;
}
class Intern {
    String name;
    int id;
    Intern(String name, int id) {
        this.name = name;
        this.id = id;
    }
}
public class E8 {
    public static void main(String[] args) {
        // int[] arr = {1,2,3,4,5};
        student[] students = new student[3];
        // {student[0]{}, student[1]{}, student[2]{};
        students[0] = new student();
        students[0].name = "Sheethu";
        students[0].USN = 100;
        System.out.println(students[0].name + ", " + students[0].USN);
        Intern[] interns = new Intern[]{
                new Intern("kushal", 101),
                new Intern("vishal",102),
                new Intern("chethan",103)
        };
        for (Intern i : interns) {
            System.out.println(i.name + ", " + i.id);
        }
    }
}
