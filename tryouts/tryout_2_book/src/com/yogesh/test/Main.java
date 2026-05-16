package com.yogesh.test;

import java.util.Scanner;

import com.yogesh.model.Book;
import com.yogesh.util.BookLogic;

public class Main {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
	        System.out.print("How many books? ");
	        int n = sc.nextInt();

	        // Calling logic from the util package
	        Book[] myBooks = BookLogic.createBooks(n);
	        BookLogic.showBooks(myBooks);

	}

}
