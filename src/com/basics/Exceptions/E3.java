package com.basics.Exceptions;

public class E3 {
   static void checkAge(int age){
        if(age >= 18){
            System.out.println("Access Granted - Eligible.");
        }else{
            throw new RuntimeException("Access Denied - not Eligible");
        }
        System.out.println("User starts the App");
    }

    public static void main(String[] args) {
        checkAge(18);
    }
}
