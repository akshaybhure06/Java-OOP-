package com.akshay.inheritance.blc;

import com.akshay.inheritance.blc.Student;
public class Hosteller extends Student
{
	 protected double hostelFee ;

	public Hosteller(int studentId, String name, double examFee,double hostelFee) {
		super(studentId, name, examFee);
		 if (hostelFee < 0) {
	           System.err.println("Hostel fees cannot be negative");
	        }
		this.hostelFee =hostelFee ;
	}

	@Override
	public String toString() {
		return "Hosteller [Student Name="+studentId+" Student Name="+name+" Student Exam Fees="+examFee+" hostelFee=" + hostelFee + "]";
	} 
	 
	 public double  payFee(double amount)
	 {
		 double totalamt=hostelFee+examFee;
			return amount-totalamt;
		 
	 }
	 
}
