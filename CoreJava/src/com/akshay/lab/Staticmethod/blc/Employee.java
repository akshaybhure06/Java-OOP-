package com.akshay.lab.Staticmethod.blc;

import java.util.Scanner;

public class Employee {

	private String name ;
	private int id ;
	private String department ;
	private double salary ;
	public Employee(String name, int id, String department, double salary) {
		super();
		this.name = name;
		this.id = id;
		this.department = department;
		this.salary = salary;
	}
	
	public static Employee createEmployeeObject()
	{
		Scanner sc=new Scanner(System.in);
		
		
		System.out.println("Enter Employee Name : ");
		String name=sc.nextLine();
		
		System.out.println("Enter Employee id : ");
		int id=Integer.parseInt(sc.nextLine());
		System.out.println("Enter Employee department : ");
		String department=sc.nextLine();
		System.out.println("Enter Employee salary : ");
		double salary=Double.parseDouble(sc.nextLine());
		
		
		return new Employee(name,id,department,salary);
	}

	@Override
	public String toString() {
		return "Employee {name=" + name + ", id=" + id + ", department=" + department + ", salary=" + salary + "";
	}
	
	public double calculateAnnualSalary() {
        double annualSalary = salary * 12;
        double bonusPercentage;

        switch (department.toLowerCase()) {
            case "sales":
                bonusPercentage = 0.10;
                break;
            case "engineering":
                bonusPercentage = 0.15;
                break;
            case "hr":
                bonusPercentage = 0.08;
                break;
            default:
                bonusPercentage = 0.05;
                break;
        }

        double bonus = annualSalary * bonusPercentage;
        double totalAnnualSalary = annualSalary + bonus;

        return totalAnnualSalary;
    }
}