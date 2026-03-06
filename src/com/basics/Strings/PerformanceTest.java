package com.basics.Strings;

public class PerformanceTest {
    public static void main(String[] args) {
        long startTime =System.currentTimeMillis();
        StringBuilder builder = new StringBuilder("java");
        for(int i=1; i<10; i++){
            builder.append("DSA");
        }
        System.out.println("Builder Time:" +
                (System.currentTimeMillis()-startTime)  +"ms");
        startTime = System.currentTimeMillis();

        StringBuffer buffer = new StringBuffer("java");
        for(int i=1; i<1000000; i++){
            buffer.append("DSA");
        }
        System.out.println("Buffer Time:" +
                (System.currentTimeMillis() - startTime)  +"ms");

    }
}
