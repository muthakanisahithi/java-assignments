package com.java.programs;

public class Weightlimit 
{
	public static void main(String[] args)
		{
				int max=15;
				int cuwt=12;
				int addwt=5;
				int tot =cuwt+addwt;
				if(max<	tot)
				{
					int total=tot-max;
					System.out.println("Exceeded by="+total+"kgs");
				}
					
				
				
			}
	}


