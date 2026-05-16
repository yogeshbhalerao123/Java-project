package com.yogesh.model;

public class Triangle extends Shape2D {

	private String angleType;
	
	public Triangle(double dim1, double dim2, String angleType) {
		super(dim1, dim2);
		this.angleType=angleType;
	}

	@Override
	public void draw() {
		 System.out.println("++++ Drawing a triangle with "+angleType+" angleType ++++");

	}

	@Override
	public void area() {
		System.out.println("+++Area :: "+(dim1*dim2*0.5)+"++++");

	}

}
