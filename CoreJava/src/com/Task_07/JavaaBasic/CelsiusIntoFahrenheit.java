package com.Task_07.JavaaBasic;

public class CelsiusIntoFahrenheit {

	public static void main(String[] args) {
		int Celsius=Integer.parseInt(args[0]);
		double Fahrenheit=((9*Celsius)/5)+32;
		System.out.println("Convert Celsius To Fahrenheit "+Fahrenheit);

	}

}
