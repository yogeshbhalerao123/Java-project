package com.yogesh.interfaces.impl;

import com.yogesh.interfaces.Speaker;

public class Preacher implements Speaker {

	 @Override
	    public void speak() {
	        System.out.println("Preacher who Preaches....");
	        System.out.println("Duration :: "+(Speaker.DURATION+5)+" mins.");
	    }

	    @Override
	    public void topic() {
	        System.out.println("Praying for Global Peace and Harmony");
	    }

}
