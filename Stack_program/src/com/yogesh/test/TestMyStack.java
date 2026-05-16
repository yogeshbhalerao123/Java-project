package com.yogesh.test;
import com.yogesh.stack.*;
public class TestMyStack {

    public static void main(String[] args) {
        MyStack stck = new MyStack();
        int element = 10;
        while (!stck.isFull()) {
            stck.push(element);
            element += 10;
        }

        stck.printStack();

        System.out.println("++++ Stack Full ++++");

        while (!stck.isEmpty()) {
            element = stck.pop();
            stck.printStack();
        }

        System.out.println("++++ Stack Empty ++++");
    }
}