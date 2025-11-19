package com.akshay.lab.elc;
import java.util.Scanner;

import com.akshay.lab.blc.EmpoyeesInfo;
public class EmployeeElc {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Employee Id : ");
		int id=Integer.parseInt(sc.nextLine());
		System.out.println("Enter Employee Name : ");
		String name=sc.nextLine();
		System.out.println("Enter Employee Salary : ");
		double salary=Double.parseDouble(sc.nextLine());
		
		EmpoyeesInfo em=new EmpoyeesInfo();
		em.getEmployeeInfo(id, name, salary);
		
		em.gradeAsPerSalary();
		em.setEmployeeInfo();
		sc.close();

	}

}
