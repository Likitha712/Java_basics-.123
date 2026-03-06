package com.basics.Oops.pillars.abstraction.interfaces;

public interface Demo {
    void display();
}
class main{
    public static void main(String[] args) {
        //Imp-- Can we create an object of an interface
        Demo obj =new Demo(){
            public void display(){
                System.out.println("Normal Code - Boilerplate Code");
        }
            };
        obj.display();
            //SCALA -Java - 8: Lambda Expressions ->One Liner
        Demo obj1 = () -> System.out.println("Scala Code");
        obj1.display();

        }
    }

