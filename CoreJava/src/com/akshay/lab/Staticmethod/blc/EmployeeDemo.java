package com.akshay.lab.Staticmethod.blc;

import java.util.Scanner;

public class EmployeeDemo {
	public static void main(String[] args) {

		
Scanner sc=new Scanner(System.in);
		
		
		System.out.println("Enter Object : ");
		int noOfObj=sc.nextInt();
		if (noOfObj<=0)
		{
			System.out.println("Error Invalid Input");
		}
		else {
		for (int i=1; i<=noOfObj;i++)
		{
			Employee emp = Employee.createEmployeeObject();
			System.out.println(emp);
			System.out.print("annualSalary="+emp.calculateAnnualSalary()+"}");
		}
	}
}
}
