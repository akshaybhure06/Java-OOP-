package com.akshay.lab.elc;
import java.util.Scanner;
import com.akshay.lab.blc.AreaOfRectScanner;
public class AoRectElc {

	public static void main(String[] args) {
		
Scanner sc=new Scanner(System.in);
System.out.println("Enter Length Value : ");
int length=Integer.parseInt(sc.nextLine());
System.out.println("Enter Breadth Value : ");
int breadth=Integer.parseInt(sc.nextLine());
int result=AreaOfRectScanner.getAreaOfrectangles(length,breadth);
System.out.println("Area Of Reactangle is :"+result);
sc.close();
	}

}
