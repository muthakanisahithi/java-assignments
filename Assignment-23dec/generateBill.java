package com.java.programs;

public class generateBill {

    static void generateBill() {
        int productPrice = 100;
        int quantity = 50;
        int discountPercentage = 50;

        int total = productPrice * quantity;
        int discount = total * discountPercentage / 100;
        int finalAmount = total - discount;

        System.out.println("Final bill amount = " + finalAmount);
    }

    public static void main(String[] args) {
        generateBill();
    }
}
