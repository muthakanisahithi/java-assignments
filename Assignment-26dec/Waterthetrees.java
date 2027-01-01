package com.java.programs;

public class Waterthetrees {
    public static void main(String[] args) {

        int trees = 10;
        int waterPerTree = 2;
        int availableWater = 18;

        int totalWater = trees * waterPerTree;

        if(totalWater > availableWater)
        {
            int extraWater = totalWater - availableWater;

            System.out.println("Extra Water Needed: " + extraWater + " litres");
        }
    }
}
