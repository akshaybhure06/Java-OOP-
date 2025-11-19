package com.akshay.lab.polymorphism.methodOveloading.LabTaskPyament.blc;



 public class Payment {

	public void  makePayment(double amount)
	{
		if(validateAmount(amount))
		{
			System.out.println("Processing payment via Cash...");
			System.out.println("Amount Paid RS :"+amount);
			System.out.println("Payment Successful!");
			}
		
		
	}
	public void makePayment(String cardHolderName, String creditCardNumber,double amount)
	{ if(validateAmount(amount) && validateCardNumber(creditCardNumber))
	{
		System.out.println("Processing payment via Credit Card...");
		System.out.println(" Card Holder:"+cardHolderName);
		System.out.println("Card Number: "+maskCardNumber(creditCardNumber));
		System.out.println("Amount Paid RS :"+amount);
		System.out.println("Payment Successful!");
		
	}
	  if (cardHolderName == null || cardHolderName.trim().isEmpty()) {
		  System.out.println("Card Holder Name cannot be empty.");
		  System.exit(0);
	        return;
	    }
	  
		
	}
	public void makePayment(String debitCardNumber, double amount)
	{
		if(validateAmount(amount) && validateCardNumber(debitCardNumber))
		{
			System.out.println("Processing payment via Debit Card...");
			System.out.println("Card Number: "+maskCardNumber(debitCardNumber));
			System.out.println("Amount Paid RS :"+amount);
			System.out.println("Payment Successful!");
			
		}
	}
	//helper
	private boolean validateAmount(double amount)
	{
		if(amount>0)
		{
			
			return true;
		}
		else {
			System.err.println("Error: Amount must be greater than zero.");
			System.exit(0);
			return false;
		}
	}
	private boolean validateCardNumber(String cardNumber)
	{
		if(cardNumber != null && cardNumber.length() == 16)
		{
			
			
			return true;
		}
		else {
			System.err.println("Invalid card number. It must be 16 digits.");
			System.exit(0);
			return false;
		}
	}
	private String maskCardNumber(String cardNumber)
	{
		String last4Digits = cardNumber.substring(cardNumber.length() - 4);
        return "****-****-****-" + last4Digits;
	}
}

