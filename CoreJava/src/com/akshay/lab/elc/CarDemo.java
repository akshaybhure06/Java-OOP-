package com.akshay.lab.elc;
import java.util.Scanner;
import com.akshay.lab.blc.*;
public class CarDemo {

	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
        System.out.print("Enter Car Model: ");
        String Cname = sc.nextLine();
        
        System.out.print("Enter Car Manufacturing year : ");
        int Cmodel = Integer.parseInt(sc.nextLine());
        if(Cmodel<2010)
        {
        	System.err.println("year must be greater than 2010");
        }
        
        else
        {
        System.out.print("Enter Car Price : ₹ ");
        double Cprice = Double.parseDouble(sc.nextLine());
       
        if(Cprice<0)
        {
        	System.err.println("Price must be positive integer");
        	
        }
        
        else
        {
		
        Car Ak =new Car (Cname , Cmodel , Cprice);
        System.out.println(Ak);
        sc.close();
        }
        }
	}

}
