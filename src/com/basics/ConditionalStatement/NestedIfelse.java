package com.basics.ConditionalStatement;

import java.util.Scanner;

public class NestedIfelse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter any number");
        int n = sc.nextInt();
        if(n % 2 ==0) {
            if (n % 4 == 0) {
                System.out.println(n + "is even & div by 4");
            } else {
                System.out.println(n + "is odd & not div by 4");
            }
        }else{
            if(n % 3 == 0){
                System.out.println(n + "is odd &div by 3");
            }else{
                System.out.println(n + "is odd & not div by 3");

            }
        }

    }
}
