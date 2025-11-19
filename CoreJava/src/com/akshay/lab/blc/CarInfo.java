package com.akshay.lab.blc;

public class CarInfo {
	String CarModelName;
	String CarName;
	double CarPrice;
	
	 public void setcarInfoData( String Mname, String Cname, double Cprice)
	 {
		 CarModelName=Mname;
			CarName= Cname;
			CarPrice =Cprice;
	 }
	 
	 public void getcarInfoData() 
	 { 
		 System.out.println("Car Model Name Is : "+CarModelName);
		 System.out.println("Car Name Is : "+CarName);
		 System.out.println("Car Price Is : "+CarPrice);
		 
	 }
	 

}
