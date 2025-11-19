package com.akshay.lab.polymorphism.methodOveloading;

public class PrintIntChar {

	public static void main(String[] args) {
		Printer p1= new Printer();
		p1.print(10, 'A');
p1.print('D',30);
	}

}
class Printer
{
public void print(int a,char b)
{
System.out.println("int a: "+a+" char b :"+b)	;
}

public void print(char a,int b)
{
System.out.println("char a: "+a+" int b :"+b)	;
}

}
