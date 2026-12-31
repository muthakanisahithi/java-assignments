package com.java.programs;

public class ParkingFee {

	public static void main(String[] args) 
	{
		int hrs=5;
		int charge=20;
		if(hrs>=3)
		{
			charge=charge+50;
		}
		System.out.println("Parking Fee="+charge);
	}

}
