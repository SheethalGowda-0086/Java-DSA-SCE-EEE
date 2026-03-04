package com.basics.oops.Pillars.abstraction.interfaces;

public interface Animal {
    // interfaces hv methods with completely empty bodies.
    // ❌interfaces dont hv normal methods
    // ✅so they exhibit 100% abstraction
    // 👉the methods are defined in the child class
    void run();
    void loves_to_eat();
}
class Rat implements Animal {
    @Override
    public void run() {
        System.out.println("Rats run fast");
    }
    @Override
    public void loves_to_eat() {
        System.out.println("Rats love to eat cheese");
    }
}
class Cat implements Animal {
    @Override
    public void run() {
        System.out.println("Cats run very fast");
    }
    @Override
    public void loves_to_eat() {
        System.out.println("Cats love to eat rats");
    }
}
class interfaceDemo {
    public static void main(String[] args) {
        Rat rat = new Rat();
        rat.run();
        rat.loves_to_eat();
        Cat bekmari = new Cat();
        bekmari.run();
        bekmari.loves_to_eat();
    }
}
