package com.basics.threads;

public class ResultDeclaration {
    void declareResult() throws Exception{
        System.out.println(" Admin Waiting for approval...");
        wait();
        System.out.println(" Exam Result Declared...!");
    }
    synchronized void appove(){
       notify();
    }


    public static void main(String[] args) throws Exception {
        ResultDeclaration rd = new ResultDeclaration();
        new Thread(() ->{
            try {
                rd.declareResult();
            }catch (Exception e) {}
        }).start();
        Thread.sleep(2000);
        new Thread(() -> rd.appove()).start();
    }
}
