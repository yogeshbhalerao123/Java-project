package com.yogesh.Test;

import com.yogesh.threads.CounterThreadRunnable;

public class TestRunnableThread {

    public static void main(String[] args) {
        CounterThreadRunnable cThread1=new com.yogesh.threads.CounterThreadRunnable("Thread-1", 5);
        CounterThreadRunnable cThread2=new CounterThreadRunnable("Thread-2", 6);
        CounterThreadRunnable cThread3=new CounterThreadRunnable("Thread-3", 7);

        //Thread t1=new Thread(cThread1);
        //t1.start();
        //Thread t2=new Thread(cThread2);
        //t2.start();
        //Thread t3=new Thread(cThread3);
        //t3.start();
        
        System.out.println(Thread.currentThread());
        for(int i=1;i<=5;i++) {
            System.out.println("MainThread => "+i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        
        System.out.println("Thread-1 is Alive -> "+cThread1.getThread().isAlive());
        System.out.println("Thread-2 is Alive -> "+cThread2.getThread().isAlive());
        System.out.println("Thread-3 is Alive -> "+cThread3.getThread().isAlive());
        
        try {
            cThread1.getThread().join();
            cThread2.getThread().join();
            cThread3.getThread().join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("Thread-1 is Alive -> "+cThread1.getThread().isAlive());
        System.out.println("Thread-2 is Alive -> "+cThread2.getThread().isAlive());
        System.out.println("Thread-3 is Alive -> "+cThread3.getThread().isAlive());
        System.out.println("+++++ MainThread Terminated +++++");
    }
}
