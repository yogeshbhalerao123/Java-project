package com.yogesh.model;

public abstract  class Shape2D {
protected double dim1;
protected double dim2;
protected String Color;

public Shape2D() {
	// TODO Auto-generated constructor stub
}

public Shape2D(double dim1,double dim2) {
	super();
	this.dim1 = dim1;
	this.dim2 = dim2;
}

public String getColor() {
	return Color;
}

public void setColor(String color) {
	Color = color;
}

abstract public void draw();
abstract public void area();
}
