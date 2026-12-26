package com.java.programs;

public class swapNumbers {

    static void swapNumbers() {
        int a = 10;
        int b = 20;
        System.out.println("number before swapping");
        System.out.println("a=" + a);
        System.out.println("b=" + b);

        int temp = a;
        a = b;
        b = temp;  

        System.out.println("number after swapping");
        System.out.println("a=" + a);
        System.out.println("b=" + b);
    }

    public static void main(String[] args) {
        swapNumbers();
    }
}
