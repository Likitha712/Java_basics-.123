package com.basics.Oops.pillars.abstraction.abstractClasses;

abstract class Vehicle {
    //Two types of methods:
    //1. Normal or concrete
    void vehicle_type(){
        System.out.println("Two wheeler or four wheeler");
    }
    //2.Abstract method
    abstract void statr();
    //This abstract method will be defined in the child class no usage
    //if there are only abstract methods -> 100% abstraction
    //if there is even 1 normal method -> not 100% abstraction
}
class Meteor350 extends Vehicle{
    @Override
    void statr() {
        System.out.println("Meteor359 starts with self.");

    }
}
class TataHexa extends Vehicle{


    @Override
    void statr() {
        System.out.println("TataHexa starts with key");
    }
}
class Demo{
    public static void main(String[] args) {
        Meteor350 bike = new Meteor350();
        TataHexa car = new TataHexa();
        bike.statr();
        bike.vehicle_type();
        car.statr();
        car.vehicle_type();
    }
}