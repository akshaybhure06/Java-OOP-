package com.akshay.lab.elc;
import com.akshay.lab.blc.getArea;
import java.util.Scanner;
public class ElcAoC {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Radius Value");
		double Result=Double.parseDouble(sc.nextLine());
		String Circle = getArea.getAreaCircle(Result);
		double areaOfcircle=Double.parseDouble(Circle);
		System.out.println("Area Of Circle is :"+areaOfcircle);
		sc.close();

	}

}
