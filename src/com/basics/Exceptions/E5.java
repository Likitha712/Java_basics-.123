package com.basics.Exceptions;

import java.io.IOException;

public class E5 {

    static void readFile() throws IOException {
        throw new IOException("Tring to read the file,");
    }

    public static void main(String[] args) {
        try {
            fuction_a();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
    static void fuction_a() throws IOException {
        fuction_b();
    }
    static void fuction_b() throws IOException {
        readFile();
    }
}
/*
⭐For checked exception we always use a try-catch block or throw
⭐The 'throws' keyword doesn't haandle the exception
⭐It only passes on the information to the calling method
⭐The calling method has to handle the exception
⭐The 'throws' keyword is used in the "method signature"
⭐The 'process' of passing on the information is called "DUCKING'
 */