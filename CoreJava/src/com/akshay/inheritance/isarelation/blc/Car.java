package com.akshay.inheritance.isarelation.blc;

public class Car extends  Vehicle
{
	protected int numberOfDoors;
	
	public Car(String make, String model, int year,int numberOfDoors) {
		super(make, model, year);
		
		this.numberOfDoors=numberOfDoors;
	}
	void displayDetails()
	{
		 super.displayDetails();
		System.out.println("No Of Door is: "+numberOfDoors) ;
	}

	

}
