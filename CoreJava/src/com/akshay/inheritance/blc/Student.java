package com.akshay.inheritance.blc;

public class Student {
	
	public class blc {

	}

	protected int studentId; 
	protected String name ; 
	protected double examFee;
	
	public Student(int studentId, String name, double examFee) {
		  if (studentId <= 0) {
			  System.err.println("Student Id cannot be zero OR -ve");
	        }
	        if (name == null || name.trim().isEmpty()) {
	            System.err.println("Name cannot be null or blank");
	        }
	        if (examFee < 0) {
	        	 System.err.println("Exam fees cannot be negative");
	        }
		this.studentId = studentId;
		this.name = name;
		this.examFee = examFee;
	}





 }
 
	
 
 
 
 

