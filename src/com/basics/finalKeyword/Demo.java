package com.basics.finalKeyword;

public final class Demo {
}
// cannot extend final class.
//class A extends class Demo {
//}
class A {
    void show() {
        System.out.println("show some data.");
    }
}
class B extends A {
//    @Override
//    void show() {
//        System.out.println("show some diff data.");
//    }
}
class C {
    final int x= 300; // it is constant
    // x=800; // cannot assign value to a final variable.
    void display(final int x) {
        // x=80; // Cannot assign a value to final parameter 'x'
    }
}