package com.basics.threads;

public class ATMTransaction extends Thread{
    public void run(){
        System.out.println("Processing ATM Transaction!");
    }

    public static void main(String[] args) {
        ATMTransaction tx = new ATMTransaction();
        System.out.println("Thread  Before State:" + tx.getState());//NEW -> Object Created
        tx.start();
        System.out.println("Thread  After State:"+ tx.getState()); // Runnable
    }
}
/*
ℹ️Code Explaination
 ⭐Initially the thread is in the NEW state.
 ⭐After calling start(), it moves to RUNNABLE state and it executes the run() method.
 ⭐the exact timming of state change will depend on the JVM Scheduler

 ℹ️ Points to remember
 ⭐Thread is created only once
 ⭐start() changes the state
 ⭐Thread cannot be restarted
 ⭐Finally state is DEAD or TERMINATED

 🟥 Bullet points for interviews/ placements
 ✅A thread can be created by extending the Threa class and overriding the run() method.
 ✅run() contains the task()
 ✅start() creates a new thread
 ✅Calling run() directly(❌ No multithreading

 */