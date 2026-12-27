package com.java.programs;

public class SimpleInterest 
{
	void  displaycalculateInterest(int p, int t, int r)
	{
		int calInt=(p * t * r) / 100;
		System.out.println("Interest="+calInt);
		
	}

	public static void main(String[] args) 
	{
		SimpleInterest i= new SimpleInterest();
		i.displaycalculateInterest(12,23,34);
	}

}
