package com.yogesh.stack.impl;

import com.yogesh.models.IStack;

public class StackImpl implements IStack {
	private int[] arr = new int[SIZE];
    private int top = -1;
	@Override
	public void push(int data) {
		 if (isFull()) {
	            System.out.println("Stack is full! Cannot push " + data);
	            return;
	        }
	        arr[++top] = data;
	        System.out.println("Pushed: " + data);
	}

	@Override
	public boolean isFull() {
		  return top == SIZE - 1;
	}

	@Override
	public int pop() {
		  if (isEmpty()) {
	            System.out.println("Stack is empty! Cannot pop.");
	            return -1; 
	        }
	        return arr[top--];
	}

	@Override
	public boolean isEmpty() {
		 return top == -1;
	}

	@Override
	public int peek() {
		 if (isEmpty()) {
	            return -1;
	        }
	        return arr[top];
	}

}
