package com.Task_07.JavaaBasic;

public class gender {

	public static void main(String[] args) {
		
	if(args.length==0)
	{
		System.out.println("Length is 0");
	}
	else if(args.length==1) {
		int num =Integer.parseInt(args[0]);
		System.out.println("The cube of "+num+ " is "+(num*num*num));
	}
	else if(args.length==2) {
		int a =Integer.parseInt(args[0]);
		int b=Integer.parseInt(args[1]);
		
		System.out.println("The Sum of " +a+" and "+b+" is :"+(a+b));
	}

	}

}
