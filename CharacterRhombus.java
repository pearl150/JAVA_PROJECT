package com.ncu;
import java.util.Scanner;

public class CharacterRhombus {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        char choice = 'Y';

        while (choice == 'Y' || choice == 'y') {
            System.out.print("Enter size: ");
            int size = scanner.nextInt();
            scanner.nextLine();

            for (int i = 1; i <= size; i++) {
                for (int j = 1; j < i; j++) {
                    System.out.print(" ");
                }
                for (int k = 1; k <= size; k++) {
                    System.out.print("* ");
                }
                System.out.println();
            }

            System.out.print("Again? (Y/N): ");
            choice = scanner.nextLine().charAt(0);
        }

        System.out.println("Done!");
        scanner.close();
    }
}4