package com.akshay.mypractice;

public class ForEachLoop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//for loop
		int arr[]= {10,20,30};
		for(int i=0;i<arr.length;i++)
		{
			System.out.println(arr[i]);
		}
		System.out.println(" Each loop");
		 int arr1[]= {10,30,50};
		 for(int a:arr1)
		 {
			 System.out.println(a);
		 }

	}

}
