package com.akshay.lab.blc;

public class Bank {

    String customerName;
    int accountNumber;
    double currentBalance;

    public static String bankName = "Bank Of India";
    public static String bankAddress = "Bhandara";
    public static String bankIFSCCode = "BKID0009207";

    public void setCustomerDetails(String name, int accNumber, double balance) {
        customerName = name;
        accountNumber = accNumber;
        currentBalance = balance;
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.err.println("Withdraw amount must be greater than 0");
        } else if (amount > currentBalance) {
            System.err.println("Insufficient balance");
        } else {
            currentBalance -= amount;
            System.out.println("Balance After Withdraw is: " + currentBalance);
        }
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.err.println("Deposit amount must be greater than 0");
        } else {
            currentBalance += amount;
            System.out.println("Balance After Deposit is: " + currentBalance);
        }
    }

    public void showCurrentBalance() {
        System.out.println("Current Balance is: " + currentBalance);
    }

    @Override
    public String toString() {
        return "Bank [customerName=" + customerName + ", accountNumber=" + accountNumber + ", currentBalance="
                + currentBalance + "]";
    }


    public void welcomeMessage() {
        System.out.println("✨ Welcome to " + bankName + " - " + bankAddress + " Branch ✨");
        System.out.println("-------------------------------------------------------------");
    }

    public void showAccountDetails() {
        System.out.println("📋 Account Details:");
        System.out.println("👤 Name         : " + customerName);
        System.out.println("🔢 Account No   : " + accountNumber);
        System.out.println("🏦 Bank         : " + bankName);
        System.out.println("📍 Branch       : " + bankAddress);
        System.out.println("🆔 IFSC Code    : " + bankIFSCCode);
        System.out.println("💰 Balance      : ₹" + currentBalance);
    }
}
