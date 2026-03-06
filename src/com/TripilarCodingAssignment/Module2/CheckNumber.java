package com.TripilarCodingAssignment.Module2;

import java.util.Scanner;

public class CheckNumber{
    public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the number:");
            int n = sc.nextInt();
            if (n % 2 == 0) {
                System.out.println(n + " is Even");
            } else {
                System.out.println(n + " is Odd");
            }
        }

}
