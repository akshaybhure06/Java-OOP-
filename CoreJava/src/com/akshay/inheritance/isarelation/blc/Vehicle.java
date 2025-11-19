package com.akshay.inheritance.isarelation.blc;

 class Vehicle {
	
	protected String make;
protected String model;
protected int year;


public Vehicle(String make, String model, int year) {
	super();
	
	 if (year <= 0) {
         System.out.println("Error Invalid Input");
         return;
     }
	this.make = make;
	this.model = model;
	this.year = year;
	
}

void displayDetails()
{
System.out.println("Make: "+make) ;
System.out.println("Model: "+model) ;
System.out.println("Year: "+year) ;
}


}
