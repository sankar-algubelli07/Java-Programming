
package com.conditional;

import java.util.Scanner;

public class WeekdayClassification {

	public static void main(String[] args) {

		// Create Scanner object to get input from the user
		Scanner sc = new Scanner(System.in);

		// Ask the user to enter a number between 1 and 7
		System.out.println("Enter a number between 1 and 7:");

		// Read the entered number
		int day = sc.nextInt();

		// Check whether the entered number is 1
		if (day == 1) {
			System.out.println("Monday");

			// Check whether the entered number is 2
		} else if (day == 2) {
			System.out.println("Tuesday");

			// Check whether the entered number is 3
		} else if (day == 3) {
			System.out.println("Wednesday");

			// Check whether the entered number is 4
		} else if (day == 4) {
			System.out.println("Thursday");

			// Check whether the entered number is 5
		} else if (day == 5) {
			System.out.println("Friday");

			// Check whether the entered number is 6
		} else if (day == 6) {
			System.out.println("Saturday");

			// Check whether the entered number is 7
		} else if (day == 7) {
			System.out.println("Sunday");

			// Execute this block if the number is not between 1 and 7
		} else {
			System.out.println("Invalid Day");
		}

		// Close the Scanner object
		sc.close();
	}
}
