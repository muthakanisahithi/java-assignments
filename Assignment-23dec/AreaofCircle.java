package com.java.programs;

public class AreaofCircle {

    static double getCircleArea() {
        double r = 2;
        double area = 3.14 * r * r;
        return area;                 // no print here
    }

    public static void main(String[] args) {
        System.out.println("area of circle=" + getCircleArea()); 
    }
}
