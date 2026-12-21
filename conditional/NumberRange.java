package com.conditional;

import java.util.Scanner;

public class NumberRange {

	public static void main(String[] args) {

		// Create Scanner object to get input from the user
		Scanner sc = new Scanner(System.in);

		// Ask the user to enter a number
		System.out.println("Enter a number :");

		// Read the number entered by the user
		int num = sc.nextInt();

		// Check whether the number is between 1 and 100 (inclusive)
		if (num >= 1 && num <= 100) {

			// Executes when both conditions are true
			System.out.println("Entered number is within the range");

		} else {

			// Executes when either condition is false
			System.out.println("Entered number is out of range");
		}

		// Close Scanner
		sc.close();
	}
}