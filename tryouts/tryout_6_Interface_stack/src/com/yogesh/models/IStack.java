package com.yogesh.models;

public interface IStack {
	 int SIZE = 5; // Interfaces constants are public static final by default
	    
	    void push(int data);
	    boolean isFull();
	    int pop();
	    boolean isEmpty();
	    int peek();
}
