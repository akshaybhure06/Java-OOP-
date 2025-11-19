package com.akshay.lab.blc;

public class Car {
	private String model;   
	private int year ;  
	private double price ;
	public Car(String model, int year, double price) 
	{
		
		this.model = model;
		this.year = year;
		this.price = price;
	}
	@Override
	public String toString() {
		return "Car [model=" + model + ", year=" + year + ", price=" + price + "]";
	}  
	
	

}
