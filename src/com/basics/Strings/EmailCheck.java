package com.basics.Strings;

import java.sql.SQLOutput;

public class EmailCheck {
    public static void main(String[] args) {
        String email1 = "student123@gmail.com";
        String email2 ="worker1_edu";
        if(email1.contains("@")&& email1.endsWith(".com")){
            System.out.println("Vaild Email");
        }else{
            System.out.println("InvalidEmail");
        }
        if(email2.contains("@")&& email1.endsWith(".com")){
            System.out.println("Vaild Email");
        }else{
            System.out.println("InvalidEmail");
        }
        String USN = "1SG23EC058";
        System.out.println(USN.startsWith("1SG"));
        System.out.println(USN.startsWith("58"));
    }
}
