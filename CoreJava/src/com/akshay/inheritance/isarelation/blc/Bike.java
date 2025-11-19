package com.akshay.inheritance.isarelation.blc;

public class Bike extends Vehicle  {
protected String type;

public Bike(String make, String model, int year,String type) {
	super(make, model, year);
	this.type = type;
}
void displayDetails()
{
	 super.displayDetails();
	System.out.println("Types: "+type) ;
}
}

