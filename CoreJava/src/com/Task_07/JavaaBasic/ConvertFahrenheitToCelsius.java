package com.Task_07.JavaaBasic;

public class ConvertFahrenheitToCelsius {

	public static void main(String[] args) {
		int Fahrenheit=Integer.parseInt(args[0]);
		double Celsius=(Fahrenheit-32)*5/9;
		System.out.println("Convert Fahrenheit To Celsius "+Celsius);

	}

}
