package com.conditional;

// Import Scanner class to accept user input
import java.util.Scanner;

// Class declaration
public class DrivingAge {

	public static void main(String[] args) {

		// Create Scanner object to read input
		Scanner sc = new Scanner(System.in);

		// Ask the user to enter their age
		System.out.println("Enter age:");

		// Read age from the user
		int age = sc.nextInt();

		// Check whether the age is 18 or above
		if (age >= 18) {

			// Executes when the condition is true
			System.out.println("You are eligible for driving");

		} else {

			// Executes when the condition is false
			System.out.println("You are not eligible for driving");
		}

		// Close Scanner object
		sc.close();
	}
}