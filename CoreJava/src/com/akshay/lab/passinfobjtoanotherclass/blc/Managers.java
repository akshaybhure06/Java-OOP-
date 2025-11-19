package com.akshay.lab.passinfobjtoanotherclass.blc;

public class Managers {
	
	private int managerId;
	private String managerName ;
	private double basicSalary ;
	private double HRAPer  ;
	private double DAPer  ;
	private double projectAllowance  ;
	public Managers(int managerId, String managerName, double basicSalary, double HRAPer, double DAPer,
			double projectAllowance) {
		super();
		this.managerId = managerId;
		this.managerName = managerName;
		this.basicSalary = basicSalary;
		this.HRAPer = HRAPer;
		this.DAPer = DAPer;
		this.projectAllowance = projectAllowance;
	}
	

	public double calculateGrossSalary()
	{
		return basicSalary +HRAPer +DAPer + projectAllowance ;
		
}
	

}
