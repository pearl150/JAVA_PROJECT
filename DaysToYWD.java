package com.ncu;

import java.util.Scanner;

public class DaysToYWD {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // DoD 1: Ask the user for total days
        System.out.print("Enter total number of days: ");
        int totalDays = sc.nextInt();

        // DoD 2: Convert using integer division and modulo
        int years = totalDays / 365;
        int remainingDays = totalDays % 365;

        int weeks = remainingDays / 7;
        int days = remainingDays % 7;

        // DoD 3: Display output
        System.out.println(years + " year(s), " + weeks + " week(s), " + days + " day(s)");

        sc.close();
    }
}

