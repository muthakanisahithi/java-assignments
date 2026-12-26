package com.java.programs;

public class Rectangle {

    void rectangleDetails() { 
        int length = 4;
        int breadth = 8;
        int area = length * breadth;
        System.out.println("area = " + area);
        int perimeter = 2 * (length + breadth);
        System.out.println("perimeter = " + perimeter);
    }

    public static void main(String[] args) {
        Rectangle r = new Rectangle();
        r.rectangleDetails(); 
    }
}
