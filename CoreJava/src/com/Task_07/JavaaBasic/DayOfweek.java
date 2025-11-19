package com.Task_07.JavaaBasic;
import java.util.Scanner;
public class DayOfweek {

	  public static void main(String[]args)
	    {
	        Scanner sc= new Scanner(System.in);
	        System.out.println("Enter Weekend day");
	        String week = sc.nextLine().toUpperCase();
	        switch(week){
	            case "MONDAY" -> System.out.println(week+" is a Weekday");
	            case "TUESDAY" -> System.out.println(week+" is a Weekday");
	            case "WEDNESDAY" -> System.out.println(week+" is a Weekday");
	            case "THURSDAY" -> System.out.println(week+" is a Weekday");
	            case "FRIDAY" -> System.out.println(week+" is a Weekday");
	            case "SATURDAY" -> System.out.println(week+" is a Weekday");
	           default-> System.out.println(week+" is a not a valid Day");
	        }
	        sc.close();
	    }

}
