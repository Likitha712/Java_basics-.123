package com.basics.threads;

public class FoodOrder extends Thread{
    String task;
    FoodOrder(String task){
        this.task = task;
    }
    public void run(){
        System.out.println(task   + "started.");
    }

    public static void main(String[] args) {
        FoodOrder cooking = new FoodOrder("Cooking");
        FoodOrder packing = new FoodOrder("Packing");
        FoodOrder delivering = new FoodOrder(" Asigning Delivery Agent");
        cooking.start();
        packing.start();
        delivering.start();
    }
}
/*
⭐Extend Thread
⭐Override run()
⭐Use start()
⭐Less flexible due to inheritance limitations
 */