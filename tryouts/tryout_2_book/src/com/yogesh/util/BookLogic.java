package com.yogesh.util;

import java.util.Scanner;

import com.yogesh.model.Book;

public class BookLogic {
	 public static Book[] createBooks(int n) {
	        Scanner sc = new Scanner(System.in);
	        Book[] books = new Book[n];
	        
	        for (int i = 0; i < n; i++) {
	            books[i] = new Book();
	            System.out.print("Enter Title: ");
	            books[i].setBookTitle(sc.nextLine());
	            System.out.print("Enter Price: ");
	            books[i].setBookPrice(sc.nextDouble());
	            sc.nextLine(); // clear buffer
	        }
	        return books;

}
	 public static void showBooks(Book[] books) {
	        System.out.println("\nBook Title");
	        for (Book b : books) System.out.println(b.getBookTitle());
	        
	        System.out.println("Price");
	        for (Book b : books) System.out.println("Rs." + b.getBookPrice());
	    }
}