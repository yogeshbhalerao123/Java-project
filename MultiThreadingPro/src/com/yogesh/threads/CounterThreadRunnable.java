package com.yogesh.threads;

public class CounterThreadRunnable implements Runnable {
    private Thread thread;
    public CounterThreadRunnable(String name, int priority) {
        thread=new Thread(this);
        thread.setName(name);
        thread.setPriority(priority);
        System.out.println(thread);
        thread.start();
    }

    public Thread getThread() {
        return thread;
    }
    @Override
    public void run() {
        for(int cnt=1;cnt<=10;cnt++) {
            System.out.println(thread.getName()+" => "+cnt);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("+++++ "+thread.getName()+" Terminated +++++");
    }
}
