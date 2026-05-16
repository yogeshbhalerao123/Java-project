package com.yogesh.model;

public class Book {
    private String title;
    private boolean available;

    public Book() {
        super();
        // TODO Auto-generated constructor stub
    }

    public Book(String title, boolean available) {
        super();
        this.title = title;
        this.available = available;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}