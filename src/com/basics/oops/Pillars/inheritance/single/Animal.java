package com.basics.oops.Pillars.inheritance.single;

public class Animal {   // parent class or super class
    void eat() {
        System.out.println("animal eats some food");
    }
}
class cat extends Animal {  // we're reusing the code without writing it again-> benefit
    void run() {
        System.out.println("cats run very fast");
    }

    public static void main(String[] args) {
        cat cat = new cat();
        cat.run(); // without inheritance/connection, we can only use run.
        cat.eat(); // with inheritance-a connection is established b/w the two classes-hence we can also use eat.
    }
}
