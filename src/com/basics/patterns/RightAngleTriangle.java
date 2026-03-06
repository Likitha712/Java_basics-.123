package com.basics.patterns;

public class RightAngleTriangle {
    static void rightTriangle(int n) {
        for (int r = 1; r <= n; r++) {
            for (int c = 1; c <= r; c++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        rightTriangle(5);
    }
}
