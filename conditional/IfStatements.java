package com.conditional;

// Take an integer input and check whether it is positive or negative.

import java.util.Scanner;

public class IfStatements {

	public static void main(String[] args) {

		// Create Scanner object to get input from the user
		Scanner sc = new Scanner(System.in);

		// Ask the user to enter a number
		System.out.println("Enter number :");

		// Read the number entered by the user
		int num = sc.nextInt();

		// Check whether the number is greater than zero
		if (num > 0) {

			// Executes when the number is positive
			System.out.println("Given number is positive");

		} else {

			// Executes when the number is zero or negative
			System.out.println("Given number is negative");
		}

		// Close Scanner
		sc.close();
	}
}