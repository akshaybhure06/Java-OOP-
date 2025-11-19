package com.akshay.lab.elc;
import com.akshay.lab.blc.EmpoyeeB;
import java.util.Scanner;
public class EmployeeElc30 {

	public static void main(String[] args) {
		
		
		EmpoyeeB ak=new EmpoyeeB();
		
		/*ak.setEmployeeDetails(102,"Akshay",50000);
		ak.getEmployeeDetails();
		ak.calculateSalaryIncrement();*/
		
		Scanner sc= new Scanner(System.in);
		
		

	        System.out.print("Enter Employee Number: ");
	        int empNo = Integer.parseInt(sc.nextLine());
	        
	        System.out.print("Enter Emplyee Name: ");
	        String name = sc.nextLine();

	        System.out.print("Enter Employee Salary : ₹ ");
	        double salary = Double.parseDouble(sc.nextLine());
	        
	        ak.setEmployeeDetails(empNo , name , salary);
	        ak.calculateSalaryIncrement();
	        sc.close();
	}

}
