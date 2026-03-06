package com.basics.Oops.pillars.inheritence.Single;

public class Animal {//Parent class/super class
    void eat(){
        System.out.println("Animal eat some food!");
    }
}
class Cat extends Animal{//Child class/sub class
    void run(){
        System.out.println("Cats run very fast.");
    }

    public static void main(String[] args) {
        Cat cat = new Cat();
        cat.run();
        cat.eat();
        }
}
