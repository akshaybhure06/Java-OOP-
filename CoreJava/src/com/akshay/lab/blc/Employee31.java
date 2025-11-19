package com.akshay.lab.blc;

public class Employee31 {

	private String firstName ;   
	private String lastName;  
	private int employeeId;  
	private  double salary ;  
	private int NoOfProject;
	 private double Total;
	

	public Employee31(String firstName, String lastName, int employeeId, double salary, int noOfProject) {
		super();
		this.firstName = firstName;
		this.lastName = lastName;
		this.employeeId = employeeId;
		this.salary = salary;
		NoOfProject = noOfProject;
		
	}



	@Override
	public String toString() {
		return "Employee31 [firstName=" + firstName + ", lastName=" + lastName + ", employeeId=" + employeeId
				+ ", salary=" + salary + ", NoOfProject=" + NoOfProject + "]";
	} 
	
	public void calculateSalary()
	{
		if(NoOfProject>5 || NoOfProject<10)
		{
			 Total=(salary+5000);
			System.out.println("Salary After NoOfProject is more than 5 and less than 10 : ₹ "+Total);
			System.out.println("updated salary: ₹ "+Total);
		}
		else if( NoOfProject<10 || NoOfProject>20)
		{
			 Total=(salary+10000);
				System.out.println("Salary After NoOfProject is more than 10 and less than 20 : ₹ "+Total);
				System.out.println("updated salary: ₹ "+Total);
			
		}
		else if(NoOfProject>20 )
		{
			 Total=(salary+15000);
				System.out.println("Salary After NoOfProject is more than 20 : ₹ "+Total);
				System.out.println("updated salary:₹ "+Total);
		}
		
	}
	
	
}
