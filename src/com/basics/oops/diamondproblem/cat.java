package com.basics.oops.diamondproblem;

public interface cat {
    default void sound() { // we can write the interface body, using default keyword.
        System.out.println("Meow!");
    }
}
interface dog {
    default void sound() {
        System.out.println("Woof!");
    }
}
class cog implements cat, dog {
    public void sound() {
        // u can use any one of these, it removes ambiguity.
        // System.out.println("some new sound!!");
        // cat.super.sound();
        dog.super.sound();
    }
}
class demo {
    public static void main(String[] args) {
        cog cog = new cog();
        cog.sound();
    }
}
