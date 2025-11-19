package com.akshay.lab.blc;
import java.util.Scanner;
public class Dog 
{
String name;
int age;
String color;


public void SetDogData()
{
 Scanner sc =new Scanner(System.in);
 System.out.println("Enter Dog Name ");
		 name=sc.nextLine();
		 System.out.println("Enter Dog age ");
		 age=Integer.parseInt(sc.nextLine());
		 System.out.println("Enter Dog color ");
		 color=sc.nextLine();
		 sc.close(); 
}
public void GetDogData()
{
	System.out.println("The Dog Name Is "+name);
	System.out.println("The Dog age Is "+age);
	System.out.println("The Dog color Is "+color);
}

}

