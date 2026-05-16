package com.yogesh.Test;

import com.yogesh.threads.CounterThread;

public class TestExtendsThread {

    public static void main(String[] args) {
        CounterThread cThread1 = new CounterThread("Thread-1", Thread.NORM_PRIORITY - 2);
        CounterThread cThread2 = new CounterThread("Thread-2", Thread.NORM_PRIORITY + 3);
        CounterThread cThread3 = new CounterThread("Thread-3", Thread.NORM_PRIORITY + 2);

        //cThread1.start();
        //cThread2.start();
        //cThread3.start();

        System.out.println(Thread.currentThread());

        for (int i = 1; i <= 5; i++) {
            System.out.println("MainThread ==> " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("Thread-1 is Alive => " + cThread1.isAlive());
        System.out.println("Thread-2 is Alive => " + cThread2.isAlive());
        System.out.println("Thread-3 is Alive => " + cThread3.isAlive());

        try {
            cThread1.join();
            cThread2.join();
            cThread3.join();
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        System.out.println("Thread-1 is Alive => " + cThread1.isAlive());
        System.out.println("Thread-2 is Alive => " + cThread2.isAlive());
        System.out.println("Thread-3 is Alive => " + cThread3.isAlive());

        System.out.println("+++++ MainThread Terminated +++++");
    }
}
