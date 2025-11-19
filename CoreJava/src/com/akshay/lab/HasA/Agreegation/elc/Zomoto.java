package com.akshay.lab.HasA.Agreegation.elc;

import com.akshay.lab.HasA.Agreegation.blc.Customer;
import com.akshay.lab.HasA.Agreegation.blc.Order;

public class Zomoto {

	public static void main(String[] args) {
		Order order = new Order("123456", "Laptop", 1200.50);
		Customer customer = new Customer("James", "james@example.com","nagpur",765465454l, order);
System.out.println(customer);
	}

}
