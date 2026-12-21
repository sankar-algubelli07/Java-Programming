package com.conditional;

import java.util.Scanner;

public class Vowels {

	public static void main(String[] args) {

		// Create Scanner object to get input from the user
		Scanner sc = new Scanner(System.in);

		// Ask the user to enter a character
		System.out.println("Enter a Character");

		// Read the first character entered by the user
		char ch = sc.next().charAt(0);

		// Check whether the character matches any lowercase vowel
		if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {

			// Executes when the character is a vowel
			System.out.println("Given Character is Vowel");

		} else {

			// Executes when the character is not a lowercase vowel
			System.out.println("Given Character is not a vowel");
		}

		// Close Scanner
		sc.close();
	}
}