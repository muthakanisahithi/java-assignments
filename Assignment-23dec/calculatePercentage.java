package com.java.programs;

public class calculatePercentage {

    static void calculatePercentage() {
        int totalmarks = 150;
        int obtainedmarks = 72;
        double per = (double) obtainedmarks / totalmarks * 100;
        System.out.println("percentage=" + per);
    }

    public static void main(String[] args) {
        calculatePercentage();
    }
}
