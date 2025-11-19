package com.akshay.lab.blc;

public class StudentsInfos {

	int studentId ;
	String studentName ;
	int studentMarks;
	char studentGrade;
	
	public void setStudentData(int id,String name,int marks)
	{
		studentId =id;
		studentName =name;
		studentMarks = marks;
	
	}
	
	/*public String setStudentData()
      {
		return "StudentsInfos[name="+studentName+", studentId="+studentId+", marks="+studentMarks+", grade="+studentGrade+"] ";
	
		}*/
	
	public void getStudentData()
    {
		
		System.out.println("Student Id is: "+studentId);
		System.out.println("Student Name is: "+studentName);
		System.out.println("Student Marks is: "+studentMarks);
		System.out.println("Student Grade is: "+studentGrade);
		}
	
      public void displayDetails()
      {
    	  if(studentMarks>90)
    	  {
    		  studentGrade='A';
    	  }
    	  else if(studentMarks>80)
    	  {
    		  studentGrade='B';
    	  }
    	  else if(studentMarks>70)
    	  {
    		  studentGrade='C';
    	  }
    	  else if(studentMarks>60)
    	  {
    		  studentGrade='D';
    	  }
    	  
    	  else {
    		  studentGrade='E';  
    	  }
      }
}
