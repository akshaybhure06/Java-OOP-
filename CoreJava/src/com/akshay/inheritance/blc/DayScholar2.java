package com.akshay.inheritance.blc;

import com.akshay.inheritance.blc.Student;

public class DayScholar2 extends Student
{

	private double transportFee;

	public DayScholar2(int studentId, String name, double examFee,double transportFee) 
	{
		super(studentId,name,examFee);
		 if (transportFee < 0) {
	            System.err.println("Transport fees cannot be negative");
	        }
		this.transportFee = transportFee;
	}

	@Override
	public String toString() {
		return "DayScholar [Student Name="+studentId+" Student Name="+name+" Student Exam Fees="+examFee+" transportFee=" + transportFee + "]";
	}

	public double payFee(double amount)
	{
		double totalamt=transportFee+examFee;
		
		
		
		return amount-totalamt;
		
	}
	}
