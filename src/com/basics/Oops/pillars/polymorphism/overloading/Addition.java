package com.basics.Oops.pillars.polymorphism.overloading;

public class Addition {
    static void add(int a ,int b){
        System.out.println(a+b);
    }
    static void add(int a ,int b ,int c){
        System.out.println(a+b+c);
    }
    static void add(float a ,float b){
        System.out.println(a+b);
        System.out.println("Float");
    }
    static void add(double a ,double b){
        System.out.println(a+b);
        System.out.println("Double");
    }
    public static void main(String[] args) {
        add(1,2,5);
        add(3,5);
        add(4.56f,6.89f);
        add(3.678,5.890);

    }
}
