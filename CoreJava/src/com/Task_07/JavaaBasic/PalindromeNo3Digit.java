package com.Task_07.JavaaBasic;

public class PalindromeNo3Digit {

	public static void main(String[] args) {
		int x=Integer.parseInt(args[0]);
		
		if (x < 0) {
            System.out.println(-1);
        } else if (x < 100 || x > 999) {
            System.out.println(-2);
        } else {
            int reverse = 0;
            int temp = x;
            while (temp > 0) {
                int digit = temp % 10;
                reverse = reverse * 10 + digit;
                temp /= 10;
            }
            if (reverse == x) {
                System.out.println(1);
            } else {
                System.out.println(0);
            }

	}
	}
}


