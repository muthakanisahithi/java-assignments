package com.java.programs;

public class Product {

    static void displayProduct() {

        String name = "Laptop";
        int price = 50000;
        String brand = "Dell";

        System.out.println(name);
        System.out.println(price);
        System.out.println(brand);
    }

    {
        displayProduct();
    }

    public static void main(String[] args) {

        Product p = new Product();

    }
}
