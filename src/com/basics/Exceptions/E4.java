package com.basics.Exceptions;

public class E4 {
    static void withdraw(int tb ,int amt){
        final int mb = 2000;
        if(mb<= tb-amt){
            System.out.println("Withdraw Succesfull.");
        }else{
            throw new RuntimeException("Minimum balance of 2000 must be maintained!");
        }
        System.out.println("Remaining Balance: "  +(tb-amt));
    }

    public static void main(String[] args) {
        withdraw(5000,3000);
    }
}


