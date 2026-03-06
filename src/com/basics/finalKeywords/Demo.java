package com.basics.finalKeywords;

public class Demo {
}
//Cannot extend a final class
//class a extends Demo{
//
//}
//class A{
//    void show(){
//        System.out.println("Show some data.");
//    }
//}
//class B extends A{
//    Overriding  is not posible
//    @Override
//    void show(){
//        System.out.println("Show some data.");
//    }
    class C{
        final int x = 200;//It is constant
    //x=300

         void display(final int x){
           // x=10
        }
    }
