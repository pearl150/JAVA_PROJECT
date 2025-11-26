package com.ncu;
interface GeometricObject {
    double getPerimeter();
    double getArea();
}

interface Resizable {
    void resize(int percent);
}

class Circle1 implements GeometricObject {

    protected double radius = 1.0;

    public Circle1() { }

    public Circle1(double radius) {
        this.radius = radius;
    }

    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    public double getArea() {
        return Math.PI * radius * radius;
    }
}

class ResizableCircle extends Circle1 implements Resizable {

    public ResizableCircle(double radius) {
        super(radius);
    }

    public void resize(int percent) {
        radius = radius * percent / 100.0;
    }
}

public class Interface {
    public static void main(String[] args) {

        ResizableCircle rc = new ResizableCircle(10);

        System.out.println("Perimeter before resize: " + rc.getPerimeter());
        System.out.println("Area before resize: " + rc.getArea());

        rc.resize(50);

        System.out.println("Perimeter after resize: " + rc.getPerimeter());
        System.out.println("Area after resize: " + rc.getArea());
    }
}