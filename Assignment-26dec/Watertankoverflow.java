
package com.java.programs;

public class Watertankoverflow {

	public static void main(String[] args) 
	{
		int capacity=100;
		int water=85;
		int addwat=20;
		int over =water+addwat;
		int overflow;
		if(over>capacity)
		{
			 overflow= over- capacity;
			System.out.println("Overflow="+overflow +"liters");
		}
			
		
		
	}

}
