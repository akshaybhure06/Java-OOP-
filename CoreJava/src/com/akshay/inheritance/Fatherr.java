package com.akshay.inheritance;

class Fatherr
{
public void house()
{
	System.out.println("3BHK House!!!!!");
}

}

class Son extends Fatherr
{
public void car()
{
	System.out.println("Audi Car");	
}
}
 class Abc
{
public static void main(String []args)
{
Son son =new Son();
son.house();
son.car();
}
}