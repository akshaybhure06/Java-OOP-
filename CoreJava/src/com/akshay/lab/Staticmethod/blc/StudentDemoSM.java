package com.akshay.lab.Staticmethod.blc;
import java.util.Scanner;

public class StudentDemoSM {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		
		System.out.println("Enter Object : ");
		int noOfObj=sc.nextInt();
		
		for (int i=1; i<=noOfObj;i++)
		{
		Student ak= Student.createStudentObject();
		System.out.println(ak);
		}
	}

}
