package com.akshay.lab.Staticmethod.blc;
 import java.util.Scanner;
 
public class ProductStaticMethod {
	
	private int id;
	private String name;
	private double price;
	private int quantity;
	public ProductStaticMethod(int id, String name, double price, int quantity) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
		this.quantity = quantity;
	
	}
	public static ProductStaticMethod createProductObject()
	{
		Scanner sc=new Scanner(System.in);

		System.out.println("Enter Product id : ");
		int id=Integer.parseInt(sc.nextLine());
		
		System.out.println("Enter Product Name : ");
		String name=sc.nextLine();
		
		System.out.println("Enter Product Price : ");
		double  price=Double.parseDouble(sc.nextLine());
		System.out.println("Enter Quantity : ");
		int quantity=Integer.parseInt(sc.nextLine());
		
		
		return new ProductStaticMethod(id,name,price,quantity);
	}
	@Override
	public String toString() {
		return "ProductStaticMethod [id=" + id + ", name=" + name + ", price=" + price + ", quantity=" + quantity + "]";
	}
	
	public double calculateTotalAmount()
	{
		double total  =price * quantity;
		double DiscountPercentage;
		if(total>1000)
		{
			DiscountPercentage=0.10;
		}
		if(total<=500)
		{
			DiscountPercentage=0.05;
		}
		else {
			
			DiscountPercentage=0.0;
		}
		
		double Discount = total * DiscountPercentage;
        double totalAmount = total - Discount;

        return totalAmount;
	}
	
}
