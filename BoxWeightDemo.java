package com.ncu;

public class BoxWeightDemo {
    public static void main(String[] args) {
        BoxWeight bw1 = new BoxWeight(10, 5, 2, 20);
        bw1.displayVolume();
        bw1.displayWeight();

        BoxWeight bw2 = new BoxWeight(bw1);
        System.out.println("Cloned Box:");
        bw2.displayVolume();
        bw2.displayWeight();

        bw2.setWidth(4);
        bw2.setHeight(3);
        bw2.setDepth(2);
        bw2.setWeight(5);
        System.out.println("After modifying dimensions:");
        bw2.displayVolume();
        bw2.displayWeight();
    }
} 