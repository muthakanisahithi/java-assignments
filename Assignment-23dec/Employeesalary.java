	package com.java.programs;
	
	public class Employeesalary 
	{
		void employeeSalary()
		{
			int basicsalary=30000;
			int hra=150000;
			int da=250000;
			int ts;
			ts=basicsalary+hra+da;
			System.out.println("totalsalary="+ts);
			
		}
	
		public static void main(String[] args) 
		{
			Employeesalary d=new Employeesalary();
			d.employeeSalary();
	
		}
	
	}
