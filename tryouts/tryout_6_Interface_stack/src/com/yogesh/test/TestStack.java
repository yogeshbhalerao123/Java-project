package com.yogesh.test;

import com.yogesh.stack.impl.StackImpl;

public class TestStack {

	public static void main(String[] args) {
		 StackImpl myStack = new StackImpl();

	        // Testing Push
	        myStack.push(10);
	        myStack.push(20);
	        myStack.push(30);

	        // Testing Peek
	        System.out.println("Current top element: " + myStack.peek());

	        // Testing Pop
	        System.out.println("Popped element: " + myStack.pop());
	        System.out.println("New top element after pop: " + myStack.peek());
	        
	        // Checking if empty/full
	        System.out.println("Is stack empty? " + myStack.isEmpty());
	        System.out.println("Is stack full? " + myStack.isFull());

	}

}
