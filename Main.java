package com.ncu;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of tyres: ");
        int N = sc.nextInt();

        Vehicle v;   // reference of base class

        if (N == 2) {
            v = new Bike();
        } else if (N == 4) {
            v = new Car();
        } else {
            v = new Vehicle();
        }

        v.display();   // runtime polymorphism
    }
}