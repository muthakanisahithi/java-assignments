package com.java.programs;

public class TotalTravelExpenses 
{
	static void displayTravelExpenses(int busfare, int foodexpenses, int hotelcharges)
	{
		int 	t=busfare+foodexpenses+hotelcharges;
		System.out.println("total="+t);
		
	}

	public static void main(String[] args) 
	{
		displayTravelExpenses(90,23,92);
	}

}
