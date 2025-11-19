package com.Task_07.JavaaBasic;

public class CriteriaCubeAdd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		if(args.length == 0)
		{
			System.out.println("The lenght is 0");
		}
		else if(args.length==1) {
			int num =Integer.parseInt(args[0]);
		System.out.println("The Cube is "+(num*num*num));
		}
		else if(args.length==2){
			int num1 =Integer.parseInt(args[0]);
			int num2 =Integer.parseInt(args[1]);
			System.out.println("The sum is "+(num1+num2));
		}
	}

}
