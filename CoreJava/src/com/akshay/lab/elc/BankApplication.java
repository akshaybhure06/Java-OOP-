package com.akshay.lab.elc;

import java.util.Scanner;
import com.akshay.lab.blc.Bank;

public class BankApplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank account = new Bank();

        account.welcomeMessage();

     
        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();

        System.out.print("Enter Opening Balance: ₹");
        double balance = sc.nextDouble();

        account.setCustomerDetails(name, accNo, balance);

       
        int choice;
        do {
            System.out.println("\n===== BANK MENU =====");
            System.out.println("1. Deposit Amount");
            System.out.println("2. Withdraw Amount");
            System.out.println("3. Show Current Balance");
            System.out.println("4. Show Account Details");
            System.out.println("5. Exit");
            System.out.print("Enter your choice (1-5): ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount to deposit: ₹");
                    double depAmount = sc.nextDouble();
                    account.deposit(depAmount);
                    break;

                case 2:
                    System.out.print("Enter amount to withdraw: ₹");
                    double withAmount = sc.nextDouble();
                    account.withdraw(withAmount);
                    break;

                case 3:
                    account.showCurrentBalance();
                    break;

                case 4:
                    account.showAccountDetails();
                    break;

                case 5:
                    System.out.println("🙏 Thank you for using " + Bank.bankName + ". Have a nice day!");
                    break;

                default:
                    System.err.println("❌ Invalid choice! Please enter a number between 1 and 5.");
            }

        } while (choice != 5);

        sc.close();
    }
}
