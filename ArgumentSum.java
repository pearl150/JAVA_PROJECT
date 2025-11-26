package com.ncu;

import java.util.Scanner;

class CheckArgumentException extends Exception {
    public CheckArgumentException(String message) {
        super(message);
    }
}

public class ArgumentSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter the number of arguments: ");
            int n = sc.nextInt();

            if (n < 5) {
                throw new CheckArgumentException("Error: At least 5 arguments are required!");
            }

            int sum = 0;
            System.out.println("Enter " + n + " integer values:");
            for (int i = 0; i < n; i++) {
                sum += sc.nextInt();
            }

            System.out.println("Sum of the entered values = " + sum);

        } catch (CheckArgumentException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
