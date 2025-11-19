

package com.akshay.lab.polymorphism.methodOveloading.LabTaskPyamente.elc;

import java.util.Scanner;


import com.akshay.lab.polymorphism.methodOveloading.LabTaskPyament.blc.Payment;

public class PayMentProcess {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Payment payment = new Payment();

        System.out.println("Payment Menu");
        System.out.println("Please select any one Payment Method from the Menu :");
        System.out.println("\t\t 1) Payment by using Cash ");
        System.out.println("\t\t 2) Payment by using Credit Card ");
        System.out.println("\t\t 3) Payment by using Debit Card ");

        int choice = Integer.parseInt(sc.nextLine());
       // sc.nextLine(); // consume leftover newline
        String name=null;
        switch (choice) {
            case 1:
                System.out.print("Enter the amount you want to pay through cash : ");
                double cashAmount = sc.nextDouble();
                payment.makePayment(cashAmount);
                break;

            case 2:
           
                System.out.print("Enter your name : ");
                name = sc.nextLine();
                if (name == null || name.trim().isEmpty()) {
                	
          		  System.err.println("Card Holder Name cannot be empty.");
          		  System.exit(0);
          	        return;
          	    }
                else {
                System.out.print("Enter your 16 digit Credit Card Number : ");
                String creditCardNumber = sc.nextLine();

                System.out.print("Enter your Payment Amount : ");
                double creditAmount = sc.nextDouble();

                payment.makePayment(name, creditCardNumber, creditAmount);
                break;
                }
            case 3:
                System.out.print("Enter your 16 digit Debit Card Number : ");
                String debitCardNumber = sc.nextLine();

                System.out.print("Enter your Payment Amount : ");
                double debitAmount = sc.nextDouble();

                payment.makePayment(debitCardNumber, debitAmount);
                break;

            default:
                System.out.println("Invalid choice. Please restart the program.");
        }

        sc.close();
    }
}
