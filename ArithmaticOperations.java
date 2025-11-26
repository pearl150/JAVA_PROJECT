package com.ncu;
 
public class ArithmaticOperations {
    public static void main(String[] args) {
        int num1 = 20;
        int num2 = 6;
        int sum = num1 + num2;
        int difference = num1 - num2;
        int product = num1 * num2;
        int quotient = num1 / num2;
        int remainder = num1 % num2;
        System.out.println("First number: " + num1);
        System.out.println("Second number: " + num2);
        System.out.println("Addition: " + sum);
        System.out.println("Subtraction: " + difference);
        System.out.println("Multiplication: " + product);
        System.out.println("Division: " + quotient);
        System.out.println("Modulus: " + remainder);
    }
}
