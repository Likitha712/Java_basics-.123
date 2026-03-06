package com.basics.LoopingStatement;

import java.util.Scanner;

public class EvenOddInRange {
    public static void main(String[] args) {
        System.out.println("Enter the range.:");
        Scanner sc = new Scanner(System.in);
        int i = sc.nextInt();
        int n=1;
        while(i<=n){
            if(i%2==0){
                System.out.println(n + " is EVEN");
            }else{
                System.out.println(n + " is ODD");
            }
            i++;
        }
    }
}
