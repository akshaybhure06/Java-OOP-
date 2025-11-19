package com.akshay.lab.blc;

public class getArea {
	public static String getAreaCircle(double radius)
	{
		if(radius<=0) {
			return ""+(-1);
		}
		else {
			final double Pi=3.14;
			double AoC=Pi*radius*radius;
			return ""+AoC;
		}
	}

}
