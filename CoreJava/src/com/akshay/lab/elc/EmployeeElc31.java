package com.akshay.lab.elc;
import java.util.Scanner;
import com.akshay.lab.blc.*;
public class EmployeeElc31 {

	public static void main(String[] args) {
		 Scanner As =new Scanner(System.in);
		 
		 System.out.println("Enter First Name : ");
		 String name=As.nextLine();
		 
		 System.out.println("Enter Last Name : ");
		 String Lname=As.nextLine();
		 
		 System.out.println("Enter Employee Id : ");
		 int id=Integer.parseInt(As.nextLine());
		 
		 System.out.println("Enter Employee Salary : ");
		 double salary=Double.parseDouble(As.nextLine());
		 System.out.println("Enter No Of Project : ");
		 int project=Integer.parseInt(As.nextLine());
		 if(project<0)
	        {
	        	System.err.println("Number of projects cannot be negative\"");
	        	
	        }
	        
	        else
	        {
		 Employee31 em= new Employee31(name, Lname, id, salary, project);
		 em.calculateSalary();
		 As.close();
	        }
	}

}
