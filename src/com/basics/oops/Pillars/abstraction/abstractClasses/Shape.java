package com.basics.oops.Pillars.abstraction.abstractClasses;

abstract class Shape {
    abstract void area(int x);
}
class Square extends Shape {
    @Override
    void area(int l) {
        System.out.println("Area of a square is:" + Math.pow(l,2));
    }
}
class Circle extends Shape {
    @Override
    void area(int r) {
        System.out.println("Area of a circle is:" + Math.PI * Math.pow(r,2));
    }
}
class demo {
    public static void main(String[] args) {
        Square square = new Square();
        Shape circle = new Circle();
        square.area(5);
        circle.area(3);
    }
}

