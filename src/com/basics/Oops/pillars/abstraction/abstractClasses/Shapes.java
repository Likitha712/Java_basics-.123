package com.basics.Oops.pillars.abstraction.abstractClasses;

abstract class Shape {
    abstract void area( int l);
}
class Square extends Shape {


    @Override
    void area(int l) {
        System.out.println(Math.pow(l,2));
    }
}
class Circle extends Shape{

    @Override
    void area(int l) {
        System.out.println(Math.PI * Math.pow(l,2));
    }
}
class Main{
    public static void main(String[] args) {
        Square square = new Square();
        Shape circle = new Circle();
        square.area(7);
        circle.area(6);
    }
}