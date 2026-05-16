package com.yogesh.interfaces.impl;

import com.yogesh.interfaces.Speaker;

public class Trainer implements Speaker {

	 @Override
	    public void speak() {
	        System.out.println("I m YURI the trainer.... Who Trains....");
	        System.out.println("Duration :: "+(Speaker.DURATION+25)+" mins.");
	    }

	    @Override
	    public void topic() {
	        System.out.println("Video to hit proper Soccer Kicks");
	    }

}
