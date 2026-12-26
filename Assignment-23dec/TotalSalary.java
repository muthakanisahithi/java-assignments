package com.java.programs;

public class TotalSalary {

    static int getTotalSalary() {
        int salary = 30000;
        int hra = 17000;
        int da = 13000;
        int ts = salary + hra + da;
        return ts;                  
    }

    public static void main(String[] args) {
        System.out.println("totalSalary=" + getTotalSalary());   // changed
    }
}
