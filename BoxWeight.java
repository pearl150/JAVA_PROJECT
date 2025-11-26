package com.ncu;

public class BoxWeight extends Box {
    private float weight;

    public BoxWeight() {
        super();
        weight = 0;
    }

    public BoxWeight(float width, float height, float depth, float weight) {
        super(width, height, depth);
        this.weight = weight;
    }

    public BoxWeight(BoxWeight bw) {
        super(bw);
        this.weight = bw.weight;
    }

    public float getWeight() {
        return weight;
    }

    public void setWeight(float weight) {
        this.weight = weight;
    }

    public void displayWeight() {
        System.out.println("Weight of box: " + weight);
    }
}