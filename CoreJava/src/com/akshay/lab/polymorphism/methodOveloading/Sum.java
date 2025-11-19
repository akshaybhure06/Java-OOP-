package com.akshay.lab.polymorphism.methodOveloading;

public class Sum {

	public static void main(String[] args) {
		sum1 m=new sum1();
	System.out.println("Sum of two integer is : "+ m.add(12,12));
	System.out.println("Sum of two double is : "+m.add(12, 12));
	System.out.println(".............................");
	System.out.println("Multiplication of two integer is : "+m.add(12.5, 6.5));
	System.out.println("Multiplication of two double is : "+m.add(3.5, 2.5));

	}

}
class sum1
{
	public int add(int num1, int num2)
	{
		return num1+num2;
	}
	public double add(double num1, double num2)
	{
		return num1+num2;
	}
	public  int multiply(int num1, int num2)
	{
		return num1*num2;
	}
	public double multiply(double num1, double num2)
	{
		return num1*num2;
	}
	
}