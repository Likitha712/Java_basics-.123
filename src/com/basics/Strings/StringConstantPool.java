package com.basics.Strings;

public class StringConstantPool {
        public static void main(String[] args) {
            // They have the same literal value "java"
            // So they point to the same Object i Heap
            String s1 = "java";
            String s2 = "java";
            System.out.println(s1 == s2 ); // Compares object
            String s3 = new String("java");
            System.out.println(s1 == s3); // They are different Object
            System.out.println(s1.equals(s3));
        }

}