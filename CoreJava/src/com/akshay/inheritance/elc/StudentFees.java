//package com.akshay.inheritance.elc;
//
//import java.util.Scanner;
//
//import com.akshay.inheritance.blc.Student;
//import com.akshay.inheritance.blc.Hosteller;
//import com.akshay.inheritance.blc.DayScholar2;
//
//public class StudentFees {
//
//	public static void main(String[] args) {
//		Scanner sc=new Scanner(System.in);
//		
//		System.out.println("Select a particular type of Student :");
//		
//		System.out.println(" 1) Hosteller Student :");
//		System.out.println(" 2) DayScholer  Student :");
//		int Select=Integer.parseInt(sc.nextLine());
//		
//		if(Select==1)
//		{
//			System.out.println("You have selected Hosteller!!!");
//			System.out.println("Enter Student Id :");
//			int Sid=Integer.parseInt(sc.nextLine());
//			System.out.println("Enter Student Name :");
//			String Sname=sc.nextLine();
//			System.out.println("Enter Exam Fees :");
//			double Exam=Double.parseDouble(sc.nextLine());
//			
//			System.out.println("Enter Hostel Fee :");
//			double Hfee=Double.parseDouble(sc.nextLine());
//			System.out.println("Enter your total Fees :");
//			double Tfee=Double.parseDouble(sc.nextLine());
//			System.out.println("Refundabale Amount is :");
//			double ReAmt=Double.parseDouble(sc.nextLine());
//			
//			Hosteller ht=new Hosteller(Sid,Sname,Exam,Hfee);
//					System.out.println(ht);
//		}
//		
//		else if(Select==2)
//		{
//			System.out.println("You have selected DayScholer!!!");
//			System.out.println("Enter Student Id :");
//			int Sid=Integer.parseInt(sc.nextLine());
//			System.out.println("Enter Student Name :");
//			String Sname=sc.nextLine();
//			System.out.println("Enter Exam Fees :");
//			double Exam=Double.parseDouble(sc.nextLine());
//			
//			System.out.println("Enter Transport Fee :");
//			double tfee=Double.parseDouble(sc.nextLine());
//			System.out.println("Enter your total Fees :");
//			double Tfee=Double.parseDouble(sc.nextLine());
//			System.out.println("Refundabale Amount is :");
//			double ReAmt=Double.parseDouble(sc.nextLine());
//			
//			DayScholar2 dt=new DayScholar2(Sid,Sname,Exam,tfee);
//					System.out.println(dt);
//		}
//		
//		else {
//			System.out.println("Enter Invalid Option");
//		}
//		sc.close();
//	}
//	
//	
//
//}


package com.akshay.inheritance.elc;

import java.util.Scanner;

import com.akshay.inheritance.blc.Hosteller;
import com.akshay.inheritance.blc.DayScholar2;

public class StudentFees {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Select a particular type of Student :");
        System.out.println(" 1) Hosteller Student");
        System.out.println(" 2) DayScholer Student");
        int select = Integer.parseInt(sc.nextLine());

        if (select == 1) {
            System.out.println("You have selected Hosteller!!!");
            System.out.print("Enter Student Id : ");
            int sid = Integer.parseInt(sc.nextLine());
            System.out.print("Enter Student Name : ");
            String sname = sc.nextLine();
            System.out.print("Enter Exam Fees : ");
            double exam = Double.parseDouble(sc.nextLine());
            System.out.print("Enter Hostel Fee : ");
            double hfee = Double.parseDouble(sc.nextLine());

            Hosteller ht = new Hosteller(sid, sname, exam, hfee);

            System.out.print("Enter your total Fees Paid : ");
            double paid = Double.parseDouble(sc.nextLine());

            double balance = ht.payFee(paid);
            if (balance > 0) {
                System.out.println("Refundable Amount is : " + balance);
            } else if (balance < 0) {
                System.out.println("Payable Amount is : " + Math.abs(balance));
            } else {
                System.out.println("Fees paid exactly!");
            }
            System.out.println(ht);

        } else if (select == 2) {
            System.out.println("You have selected DayScholer!!!");
            System.out.print("Enter Student Id : ");
            int sid = Integer.parseInt(sc.nextLine());
            System.out.print("Enter Student Name : ");
            String sname = sc.nextLine();
            System.out.print("Enter Exam Fees : ");
            double exam = Double.parseDouble(sc.nextLine());
            System.out.print("Enter Transport Fee : ");
            double tfee = Double.parseDouble(sc.nextLine());

            DayScholar2 ds = new DayScholar2(sid, sname, exam, tfee);

            System.out.print("Enter your total Fees Paid : ");
            double paid = Double.parseDouble(sc.nextLine());

            double balance = ds.payFee(paid);
            if (balance > 0) {
                System.out.println("Refundable Amount is : " + balance);
            } else if (balance < 0) {
                System.out.println("Payable Amount is : " + Math.abs(balance));
            } else {
                System.out.println("Fees paid exactly!");
            }
            System.out.println(ds);

        } else {
            System.out.println("Invalid Option!");
        }

        sc.close();
    }
}

