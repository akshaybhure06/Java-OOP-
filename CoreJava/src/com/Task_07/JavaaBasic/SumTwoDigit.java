package com.Task_07.JavaaBasic;

public class SumTwoDigit {

	public static void main(String[] args) {
int x=Integer.parseInt(args[0]);
int sum = x / 10 + x % 10;

        if (x >= 10 && x <= 99) {
            System.out.println(sum);
        } else if (x < 0) {
            System.out.println(-3);
        } else if (x > 99) {
            System.out.println(-2);
        } else {
            System.out.println(-1);
        }
   
	}

}
