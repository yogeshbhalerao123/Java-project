package com.yogesh.test;
import com.yogesh.model.*;
import com.yogesh.model.Triangle;

public class TetsAbstract {

	public static void main(String[] args) {
		Rectangle r= new Rectangle(2.4,3.2,4);
		Triangle t = new Triangle(4.2,5.3, "ACUTE");
		r.setColor("BLUE");
		t.setColor("GREEN");
		processShapes(r);
		processShapes(t);
	}
	private static void processShapes(Shape2D shape) {
	    if (shape instanceof Rectangle) {
	        System.out.println("Shape is refering to Rectangle");
	    } else if (shape instanceof Triangle) {
	        System.out.println("Shape is refering to Triangle");
	    }

	    shape.draw();
	    shape.area();
	    System.out.println("Color :: " + shape.getColor());
	    System.out.println("====================");
	}
}
