package com.akshay.lab.Staticmethod.elc;

import java.util.Scanner;

import com.akshay.lab.Staticmethod.blc.ProductStaticMethod;

public class ProductStaticMethodDemo {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
		
		
		System.out.println("Enter Object : ");
		int noOfObj=sc.nextInt();
		
		for (int i=1; i<=noOfObj;i++)
		{
			ProductStaticMethod ak= ProductStaticMethod.createProductObject();
		System.out.println(ak);
		System.out.print("Total Amount (after discount):="+ak.calculateTotalAmount()+"}");
		}
		}
	}

	


