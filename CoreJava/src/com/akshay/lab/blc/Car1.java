package com.akshay.lab.blc;

public class Car1 {
	private String make;
	private String model;
	private int year;
	private Engine engine;
	public Car1(String make, String model, int year,Engine engine) {
		if(year<=0)
		{
			System.err.println("Error Invalid Input");
			System.exit(0);
		}

		this.make = make;
		this.model = model;
		this.year = year;
		this.engine=new Engine("Battery",1200);
		
	}
	@Override
	public String toString() {
		return "Car1 [make=" + make + ", model=" + model + ", year=" + year + ", engine=" + engine + "]";
	}
	
	
	

}
