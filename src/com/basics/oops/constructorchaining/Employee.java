package com.basics.oops.constructorchaining;

public class Employee {
    int id;
    String name;
    double salary;
    static String company = "Bosch";
    Employee() {
        this(0,"not assigned", 0.0);
    }
    Employee(int id, String name) {
        this(id, name, 30000);
    }

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    void display() {
        System.out.println(id + " " + name + " " + salary + " " + company);
    }

    public static void main(String[] args) {
        Employee e1 = new Employee();
        Employee e2 = new Employee(23,"sachin");
        Employee e3 = new Employee(28, "surya", 35000);
        e1.display();
        e2.display();
        e3.display();
    }
}
