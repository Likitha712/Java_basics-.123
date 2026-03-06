package com.basics.threads;

public class Counterr {
    int count = 0;
    synchronized void  incrment(){
        count++;
    }

    public static void main(String[] args) throws Exception {
        Counterr c = new Counterr();
        Thread t1 = new Thread(() -> {
            for (int i=0; i<1000; i++){
                c.incrment();
            }
        });
        Thread t2 = new Thread(() -> {
            for (int i=0; i<1000; i++){
                c.incrment();
            }
        });
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("The final count is: "+ c.count);
    }
}
