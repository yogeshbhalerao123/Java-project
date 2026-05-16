package com.yogesh.testOverloading;
import com.yogesh.MethodOverlOading.*;
public class TestMethod {
	public static void main(String[] args) {
		MethodOverloading obj = new MethodOverloading();
		obj.sum(3, 4);
		obj.sum(3, 4, 5);
		obj.sum(3.2, 4.3);
		obj.sum(2, 3.5);
		obj.sum(5.2, 2);

	} 
}
