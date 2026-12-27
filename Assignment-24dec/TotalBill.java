package com.java.programs;

public class TotalBill 
{
	static void showcalculateBill(int price, int quantity)
	{
		int bill=price*quantity;
		System.out.println("totalbill="+bill);
	}

	public static void main(String[] args) 
	{
		showcalculateBill(34,45);
		

	}

}
