package com.akshay.lab.blc;
import java.util.Scanner;
public class DogParameter {
	
 String Name;
 int Age;
 String Color;
 
 public void SetDogData(String iden, int id, String identify)
 {
	 Name=iden;
	 Age=id;
	 Color=identify;
 }
 public void GetDogData() {
 
 System.out.println("Dog Name is "+Name);
 System.out.println("Dog Age is "+Age);
 System.out.println("Dog Color is "+Color);
 }
 }

