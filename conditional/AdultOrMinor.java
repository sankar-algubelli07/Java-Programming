package com.conditional;

// Import Scanner class to take input from the user
import java.util.Scanner;

// Class declaration
public class AdultOrMinor {

	public static void main(String[] args) {

		// Create Scanner object to read user input
		Scanner sc = new Scanner(System.in);

		// Ask the user to enter their age
		System.out.println("Enter age:");

		// Read age from the user
		int age = sc.nextInt();

		// Check whether age is greater than or equal to 18
		if (age >= 18) {

			// Executes when the condition is true
			System.out.println("You are Adult");

		} else {

			// Executes when the condition is false
			System.out.println("You are Minor");
		}

		// Close Scanner object
		sc.close();
	}
}