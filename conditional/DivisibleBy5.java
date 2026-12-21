package com.conditional;

// Import Scanner class to accept input from the user
import java.util.Scanner;

// Class declaration
public class DivisibleBy5 {

	public static void main(String[] args) {

		// Create Scanner object to read keyboard input
		Scanner sc = new Scanner(System.in);

		// Ask the user to enter a number
		System.out.println("Enter a number:");

		// Read the integer entered by the user
		int num = sc.nextInt();

		// Check whether the number is exactly divisible by 5
		// % operator returns the remainder
		if (num % 5 == 0) {

			// Executes when the remainder is 0
			System.out.println("Given number is divisible by 5");

		} else {

			// Executes when the remainder is not 0
			System.out.println("Given number is not divisible by 5");
		}

		// Close Scanner object
		sc.close();
	}
}