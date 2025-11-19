package com.Task_07.JavaaBasic;

public class Interest {
public static void main(String[] args) {
	double principle=10;
	double rate=10;
	double amount=principle*((1+rate/100)*(1+rate/100)*(1+rate/100));
System.out.println(amount);
}
}
