package com.yogesh.interfaces.impl;

import com.yogesh.interfaces.Speaker;

public class Politician implements Speaker {

	@Override
	public void speak() {
	    System.out.println("Ploitician speaks on Ploitical Pros/Cons...");
	    System.out.println("Duration :: "+(Speaker.DURATION+10)+" mins.");
	}

	@Override
	public void topic() {
	    System.out.println("India's Position in global Covid-19 Pandemic");
	}

}
