package com.basics.Exceptions;

public class E2 {
    public static void main(String[] args) {
        int i, j, k = 0;
        i = 10;
        j = 2;
        try {
            k = i / j;
            String str = "SNPSU";
            System.out.println(str.charAt(9));
        } catch (ArithmeticException |StringIndexOutOfBoundsException e){
            System.out.println("Error!");
        }finally{
            System.out.println("Cannot divide by 2");
        }
        System.out.println("The value of k is :0");
    }

}
