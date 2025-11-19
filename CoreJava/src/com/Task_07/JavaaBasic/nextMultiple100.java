package com.Task_07.JavaaBasic;

public class nextMultiple100 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int x=Integer.parseInt(args[0]);
		
		   if (x <= 0) {
	            System.out.println(-1);
	        } 
		   else {
	            int multiple = (x / 100 + 1) * 100;
	            System.out.println(multiple);
	        }

	}

}
