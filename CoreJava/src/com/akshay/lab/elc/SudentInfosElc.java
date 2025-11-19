package com.akshay.lab.elc;
import java.util.Scanner;

import com.akshay.lab.blc.StudentsInfos;
public class SudentInfosElc {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Student Id : ");
		int id=Integer.parseInt(sc.nextLine());
		System.out.println("Enter Student Name : ");
		String name=sc.nextLine();
		System.out.println("Enter Student Marks : ");
		int marks=Integer.parseInt(sc.nextLine());
		  
		StudentsInfos st = new StudentsInfos();
		st.setStudentData(id, name, marks);
		st.displayDetails();
		st.getStudentData();
		sc.close();
		

	}

}
