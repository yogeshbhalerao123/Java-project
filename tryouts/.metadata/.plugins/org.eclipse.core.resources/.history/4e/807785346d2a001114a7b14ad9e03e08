package com.yogesh.models;

public class Rectangle {
    private double length;
    private double breadth;

    // Constructor for default values (0, 0)
    public Rectangle() {
        this.length = 0;
        this.breadth = 0;
    }

    // Constructor for external values
    public Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    // Accessors (Getters)
    public double getLength() { return length; }
    public double getBreadth() { return breadth; }

    // Mutators (Setters)
    public void setLength(double length) { this.length = length; }
    public void setBreadth(double breadth) { this.breadth = breadth; }

    // Method to calculate area
    public double calculateArea() {
        return length * breadth;
    }

    // Method to display all information
    public void displayInfo() {
        System.out.println("Rectangle: [Length = " + length + 
                           ", Breadth = " + breadth + 
                           ", Area = " + calculateArea() + "]");
    }
}
