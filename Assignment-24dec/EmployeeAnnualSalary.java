package com.java.programs;

public class EmployeeAnnualSalary 
{
	void calculateAnnualSalary(int monthlySalary)
	{
		int annualSalary=12*monthlySalary;
		System.out.println("annualsalary="+annualSalary);
	}

	public static void main(String[] args) 
	{
		EmployeeAnnualSalary e=new EmployeeAnnualSalary();
		e.calculateAnnualSalary(300000);

	}

}
