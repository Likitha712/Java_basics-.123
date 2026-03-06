package com.basics.LoopingStatement;

public class ForLoop1toN {
    public static void main(String[] args) {
        int n = 10;
        for(int i=1; i<=n;i++){
            System.out.println(i + "\t");//t=1 tb=4 spaces
        }

        for(int i=n; i>=1;i--){
            System.out.println(i + "\t");//t=1 tb=4 spaces
        }
    }
}
