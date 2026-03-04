package com.basics.oops.Pillars.abstraction.interfaces;

public interface Demo {
    void display();
}
class Main {
    public static void main(String[] args) {
        // can we create an object of an interface
        Demo obj = new Demo() {
            @Override
            public void display() {
                System.out.println("normal code - boilerplate code");
            }
        };
        // java is inspired by another lang called SCALA
        obj.display();
        // SCALA-java-8: lambda expressions ->
        Demo obj1 = () -> System.out.println("scala code");
        obj1.display();
    }
}

