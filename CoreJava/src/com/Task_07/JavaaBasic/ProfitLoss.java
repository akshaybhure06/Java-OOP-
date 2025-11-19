package com.Task_07.JavaaBasic;

public class ProfitLoss 
{
	public static void main(String[] args) 
	{
		int SP=1000;
		int	CP=1500;
		double Profit = SP-CP;
        double Loss = CP-SP;
        double Profit_percentage = (Profit/CP)*100;
        double Loss_percentage = (Loss/CP)*100;
		System.out.println("Profit_percentage "+String.format("%.2f",Profit_percentage)+"%");
		System.out.println("Loss_percentage@ "+String.format("%.2f",Loss_percentage)+"%");
		System.out.println("Profit "+Profit);
		System.out.println("Loss  "+Loss);


	}
}
