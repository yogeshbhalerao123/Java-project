package com.yogesh.threads;

public class CounterThread extends Thread {
	public CounterThread(String name,int priotity)
	{
		this.setName(name);
		this.setPriority(priotity);
		System.out.println(this);
		this.start();
	}
	
	public void run()
	{
		for(int cnt=1;cnt<=10;cnt++)
		{
			System.out.println(this.getName()+"=>"+cnt);
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		System.out.println("++++"+this.getName()+" Terminated+++");
	}

}
