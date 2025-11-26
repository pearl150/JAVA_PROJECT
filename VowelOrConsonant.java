package com.ncu;
import java.util.Scanner;
public class VowelOrConsonant {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a single character: ");
        String input = scanner.nextLine();

        if (input.length() != 1) {
            System.out.println("Error: Please enter one character.");
        } else {
            char character = input.charAt(0);

            if (Character.isLetter(character)) {
                if (character == 'a' || character == 'e' || character == 'i' || 
                    character == 'o' || character == 'u' || 
                    character == 'A' || character == 'E' || 
                    character == 'I' || character == 'O' || 
                    character == 'U') {
                    System.out.println("Vowel");
                } else {
                    System.out.println("Consonant");
                }
            } else {
                System.out.println("Error: Please enter a letter.");
            }
        }

        scanner.close();
    }
}
