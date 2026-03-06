package com.basics.garbageCollection;

public class GCExample {
        public static void main(String[] args) {
            String s1 = new String("Java");
            String s2 = new String("Python");
            s1 = s2;
            System.gc(); // We wrote this in previous versions
            // Now it is not mandatory
            // Now, int the SCP -> "JAVA: is not available
            // This proves that garbage Collection is Automatic
            System.out.println(s1);
        }
    }


