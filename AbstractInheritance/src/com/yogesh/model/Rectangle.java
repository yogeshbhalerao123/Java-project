package com.yogesh.model;

public class Rectangle extends Shape2D {

	private int sides;
	
	
	public Rectangle(double dim1, double dim2,int sides) {
		super(dim1, dim2);
		this.sides=sides;
		// TODO Auto-generated constructor stub
	}

	@Override
	public void draw() {
	
   System.out.println("++++ Drawing a rectangle with "+sides+" sides ++++");
	}

	@Override
	public void area() {
		System.out.println("+++Area :: "+(dim1+dim2)+"++++");
		
	}

}
