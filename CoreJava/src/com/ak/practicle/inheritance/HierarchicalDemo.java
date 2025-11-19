package com.ak.practicle.inheritance;

import java.util.Scanner;

class Shape 
{
protected double x;
public Shape(double x)
{
this.x=x;
System.out.println("x value is : "+x);
}
}
class Circle  extends Shape
{
final double PI=3.14;
public Circle (double radius)
{
	super(radius);
	
}
public void getAreaOfCircle()
{
double area=PI*x*x;
System.out.println("Area of circle is : "+area);
}
}
class Reactangle extends Shape
{
protected int length,breadth;
public Reactangle(int length,int breadth)
{
super(length);
this.breadth=breadth;
}
public void getAreaOfRectangle()
{
double area =super.x* this.breadth;
System.out.println("Area of Reactangle is : "+area);
}
}
public class HierarchicalDemo {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
System.out.println("Enter the Radius : ");
 double radius=Double.parseDouble(sc.nextLine());
 Circle circle=new Circle(radius);
 circle.getAreaOfCircle();
 System.out.println("...........");
 Reactangle reactangle=new Reactangle(10,5);
 reactangle.getAreaOfRectangle();

	}

}
