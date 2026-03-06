package com.basics.Oops.pillars.inheritence.Hybrid;

interface sports{
    void play();
}
class Person{
    String name;
    Person(String name){
        this.name = name;
    }
}
public class Student extends Person implements sports{
    Student(String name){
        super(name);//Here we call the parent class constructor
    }
    @Override
    public void play(){
        System.out.println(name + " plays football.");
    }

    public static void main(String[] args) {
        Student student = new Student("Ronnie");
        student.play();
    }
}
