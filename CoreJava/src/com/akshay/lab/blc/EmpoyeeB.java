package com.akshay.lab.blc;

public class EmpoyeeB {
	int employeeNumber;
	String employeeName ;
	  double employeeSalary; 
	  double Total;
	  
	  public void setEmployeeDetails(int employeeNumber , String employeeName, double employeeSalary)
	  {
		  this.employeeNumber=employeeNumber;
			this.employeeName =employeeName;
			 this. employeeSalary=employeeSalary;  
		  
	  }
	public void calculateSalaryIncrement() 
	{
		if(employeeSalary<50000)
		{
			 Total=(employeeSalary*0.10);
			System.out.println("Salary After 10% Increment : ₹ "+employeeSalary);
			System.out.println("Total Salary After 10% Increment : ₹ "+(Total+employeeSalary));
		}
		else if( employeeSalary<80000)
		{
			 Total=(employeeSalary*0.07);
				System.out.println("Salary After 7% Increment : ₹ "+employeeSalary);
				System.out.println("Total Salary After 7% Increment : ₹ "+(Total+employeeSalary));
			
		}
		else if(employeeSalary>80000 )
		{
			 Total=(employeeSalary*0.05);
				System.out.println("Salary After 5% Increment : ₹ "+employeeSalary);
				System.out.println("Total Salary After 5% Increment : ₹ "+(Total+employeeSalary));
		}
	}
	public void getEmployeeDetails()
	{
		System.out.println("Employee Number is:"+employeeNumber);
		System.out.println("Employee Name is:"+employeeName);
		System.out.println("Employee Salary is:"+employeeSalary);
		
	}	 
}
