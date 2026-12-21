package com.conditional;

import java.util.Scanner;

public class UpperLowerCases {

	public static void main(String[] args) {

		// Create Scanner object to get input from the user
		Scanner sc = new Scanner(System.in);

		// Ask the user to enter a character
		System.out.println("Enter Character :");

		// Read the first character entered by the user
		char ch = sc.next().charAt(0);

		// Check whether the character is between A and Z
		if (ch >= 'A' && ch <= 'Z') {
			System.out.println("Given character is Upper Case");

			// Check whether the character is between a and z
		} else if (ch >= 'a' && ch <= 'z') {
			System.out.println("Given character is Lower Case");

			// Executes when the character is not an English alphabet letter
		} else {
			System.out.println("The entered value is not an Alphabet");
		}

		// Close Scanner
		sc.close();
	}
}