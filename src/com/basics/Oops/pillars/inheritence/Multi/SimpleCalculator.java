package com.basics.Oops.pillars.inheritence.Multi;

public class SimpleCalculator {
    void add(int a,int b){
        System.out.println(a+b);
    }
    void subtract(int a, int b){
        System.out.println(a-b);
    }

}
class AdvancedCalculator extends SimpleCalculator{
    void divide(int a, int b){
        System.out.println(a/b);
    }
    void multipy(int a, int b){
        System.out.println(a*b);
    }
}
class SuperAdvancedCalculator extends AdvancedCalculator{
    void square (int x){
        System.out.println(Math.pow(x,2));
    }
    void cube(int x){
        System.out.println(Math.pow(x,3));
    }

    public static void main(String[] args) {
        System.out.println("====================================");
        SimpleCalculator c1 = new SimpleCalculator();
        c1.add(1,2);
        c1.subtract(4,5);
        System.out.println("====================================");
        AdvancedCalculator c2 = new SuperAdvancedCalculator();
        c2.add(29,43);
        c2.subtract(45,32);
        c2.multipy(23,5);
        c2.divide(4,8);

        System.out.println("====================================");
        SuperAdvancedCalculator c3 = new SuperAdvancedCalculator();
        c3.square(6);
        c3.subtract(47,98);
        c3.divide(34,5);
        c3.add(488,67889);
        c3.multipy(46,84);
        System.out.println("====================================");
    }
}