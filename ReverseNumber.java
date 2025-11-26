package com.ncu;


import java.util.Scanner;

public class ReverseNumber {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a 3-digit number: ");
        int number = scanner.nextInt();
        scanner.close();

        if (number >= 100 && number <= 999) {
            int originalNumber = number;
            int reversedNumber = 0;

            int lastDigit = number % 10;
            reversedNumber = reversedNumber * 10 + lastDigit;
            number = number / 10;

            int middleDigit = number % 10;
            reversedNumber = reversedNumber * 10 + middleDigit;
            number = number / 10;

            int firstDigit = number % 10;
            reversedNumber = reversedNumber * 10 + firstDigit;

            System.out.println("The reversed number of " + originalNumber + " is: " + reversedNumber);
        } else {
            System.out.println("Error: Please enter a valid 3-digit number (100-999).");
        }
    }
}