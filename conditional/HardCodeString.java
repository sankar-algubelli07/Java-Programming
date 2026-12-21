package com.conditional;

import java.util.Scanner;

// Store a hardcoded password and compare it with user input

public class HardCodeString {

	public static void main(String[] args) {

		// Create Scanner object to get input from the user
		Scanner sc = new Scanner(System.in);

		// Store the hardcoded password
		String password = "Java123";

		// Ask the user to enter a password
		System.out.println("Enter Password:");

		// Read the password entered by the user
		String input = sc.nextLine();

		// Compare both strings using the equals() method
		if (password.equals(input)) {

			// Executes when both strings match
			System.out.println("Access Granted");

		} else {

			// Executes when both strings do not match
			System.out.println("Access Denied");
		}

		// Close Scanner
		sc.close();
	}
}