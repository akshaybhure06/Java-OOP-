package com.akshay.lab.blc;

public class LionInfo {
 String lionName;
 String lionColor;
 double lionWeigth;
 int lionAge;
 
 
 public void setLionInfo(String name,String color,double weight, int age)
 {
	 lionName = name;
	 lionColor=color;
	  lionWeigth=weight;
	 lionAge=age;
 }
 public void getLionInfo()
 {
	 System.out.println("Lion Name Is : "+lionName);
	 System.out.println("Lion Color Is : "+lionColor);
	 System.out.println("Lion Weight Is : "+lionWeigth);
	 System.out.println("Lion Age Is : "+lionAge);
 }
 
 public void roar()
 {
	System.out.println(lionName+" lets out a migthy ROAR!") ;
	 
 }
 public void hunt()
 {
	 System.out.println(lionName+" Is Hunting For Prey") ;
 }
 public void sleep()
 
 {
	 System.out.println(lionName+" Is Sleeping Soundly") ;
 }
 
}
