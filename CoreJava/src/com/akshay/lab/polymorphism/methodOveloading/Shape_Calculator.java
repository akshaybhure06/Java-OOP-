package com.akshay.lab.polymorphism.methodOveloading;

public class Shape_Calculator {

	public static void main(String[] args) {
		ShapeCalculator calc = new ShapeCalculator();

        System.out.println("Area of square (side=5): " + calc.calculateArea(5));
        System.out.println("Area of rectangle (length=4, width=6): " + calc.calculateArea(4, 6));
        System.out.println("Area of circle (radius=3.5): " + calc.calculateArea(3.5));

	}

}

class ShapeCalculator
{
	public int calculateArea (int side)
	{
		return (side * side);
	}
	public int calculateArea (int length, int width)
	{
return 	(length * width);	
	}
	public double calculateArea (double radius)
	{
		return Math.PI * radius * radius;
	}
}