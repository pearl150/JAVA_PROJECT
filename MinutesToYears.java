package com.ncu;

public class MinutesToYears {
	import java.util.Scanner;

	public class MinutesToHours {
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);

	        // Take input from user
	        System.out.print("Enter total minutes: ");
	        int totalMinutes = scanner.nextInt();

	        // Convert to hours and minutes
	        int hours = totalMinutes / 60;
	        int minutes = totalMinutes % 60;

	        // Output the result
	        System.out.println(totalMinutes + " minutes = " + hours + " hour(s) and " + minutes + " minute(s)");

	        scanner.close();
	    }
	}
}
