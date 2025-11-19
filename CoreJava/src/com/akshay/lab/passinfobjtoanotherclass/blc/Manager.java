package com.akshay.lab.passinfobjtoanotherclass.blc;

public class Manager {
	
	private int employeeId;
	private String employeeName ;
	private double basicSalary ;
	private double HRAPer ;
	private double DAPer  ;
	
	public Manager(int employeeId, String employeeName, double basicSalary, double HRAPer, double DAPer) 
	{
		super();
		this.employeeId = employeeId;
		this.employeeName = employeeName;
		this.basicSalary = basicSalary;
		this.HRAPer = HRAPer;
		this.DAPer = DAPer;
		
	}
	
	
	
		public double calculateGrossSalary()
		{
			return basicSalary + HRAPer + DAPer ;
			
	}
	
	
}
